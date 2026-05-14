package com.smartlogistics.config;

import com.smartlogistics.domain.product.CompositeProduct;
import com.smartlogistics.domain.product.Product;
import com.smartlogistics.domain.product.SimpleProduct;
import com.smartlogistics.domain.stock.Stock;
import com.smartlogistics.domain.user.Permission;
import com.smartlogistics.domain.user.Role;
import com.smartlogistics.domain.user.RoleName;
import com.smartlogistics.domain.user.User;
import com.smartlogistics.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final StockRepository stockRepository;
    private final StockMovementRepository stockMovementRepository; // As requested in prompt

    @Override
    public void run(String... args) throws Exception {
        log.info("Initializing data...");

        // Permissions
        Permission pProductCreate = createPermissionIfNotFound("PRODUCT_CREATE", "Ürün oluşturma");
        Permission pProductView = createPermissionIfNotFound("PRODUCT_VIEW", "Ürün görüntüleme");
        Permission pStockUpdate = createPermissionIfNotFound("STOCK_UPDATE", "Stok güncelleme");
        Permission pOrderCreate = createPermissionIfNotFound("ORDER_CREATE", "Sipariş oluşturma");
        Permission pOrderView = createPermissionIfNotFound("ORDER_VIEW", "Sipariş görüntüleme");
        Permission pOrderPrepare = createPermissionIfNotFound("ORDER_PREPARE", "Siparişi hazırlama");
        Permission pOrderShip = createPermissionIfNotFound("ORDER_SHIP", "Siparişi kargolama");
        Permission pPaymentProcess = createPermissionIfNotFound("PAYMENT_PROCESS", "Ödeme işlemleri");
        Permission pShipmentUpdate = createPermissionIfNotFound("SHIPMENT_UPDATE", "Kargo güncelleme");
        Permission pLogView = createPermissionIfNotFound("LOG_VIEW", "Logları görüntüleme");

        // Roles
        Role adminRole = createRoleIfNotFound(RoleName.ADMIN, "Admin Rolü",
                Arrays.asList(pProductCreate, pProductView, pStockUpdate, pOrderCreate, pOrderView, pOrderPrepare, pOrderShip, pPaymentProcess, pShipmentUpdate, pLogView));

        Role warehouseRole = createRoleIfNotFound(RoleName.WAREHOUSE_STAFF, "Depo Görevlisi Rolü",
                Arrays.asList(pProductView, pStockUpdate, pOrderView, pOrderPrepare, pOrderShip));

        Role customerRole = createRoleIfNotFound(RoleName.CUSTOMER, "Müşteri Rolü",
                Arrays.asList(pProductView, pOrderCreate, pOrderView, pPaymentProcess));

        Role courierRole = createRoleIfNotFound(RoleName.COURIER, "Kurye Rolü",
                Arrays.asList(pOrderView, pShipmentUpdate));

        Role procurementRole = createRoleIfNotFound(RoleName.PROCUREMENT, "Satın Alma Rolü",
                Arrays.asList(pProductView, pStockUpdate));

        // Users
        createUserIfNotFound("Admin User", "admin@smart.com", "123456", adminRole);
        createUserIfNotFound("Warehouse User", "warehouse@smart.com", "123456", warehouseRole);
        createUserIfNotFound("Customer User", "customer@smart.com", "123456", customerRole);
        createUserIfNotFound("Courier User", "courier@smart.com", "123456", courierRole);
        createUserIfNotFound("Procurement User", "procurement@smart.com", "123456", procurementRole);

        // Products
        Product kalem = createSimpleProductIfNotFound("Kalem", "PRD-KALEM-001", "10.00", 20);
        Product mouse = createSimpleProductIfNotFound("Mouse", "PRD-MOUSE-001", "250.00", 10);
        Product ram = createSimpleProductIfNotFound("RAM 16GB", "PRD-RAM-001", "1500.00", 5);
        Product cpu = createSimpleProductIfNotFound("CPU i5", "PRD-CPU-001", "4500.00", 3);
        Product pcCase = createCompositeProductIfNotFound("Bilgisayar Kasası", "PRD-CASE-001", "2000.00", 2);

        // Stocks
        createStockIfNotFound(kalem, 100);
        createStockIfNotFound(mouse, 50);
        createStockIfNotFound(ram, 20);
        createStockIfNotFound(cpu, 15);
        createStockIfNotFound(pcCase, 5);

        log.info("Data initialization finished.");
    }

    private Permission createPermissionIfNotFound(String name, String description) {
        return permissionRepository.findByActionName(name).orElseGet(() -> {
            Permission permission = Permission.builder()
                    .actionName(name)
                    .description(description)
                    .build();
            return permissionRepository.save(permission);
        });
    }

    private Role createRoleIfNotFound(RoleName name, String description, List<Permission> permissions) {
        return roleRepository.findByName(name).orElseGet(() -> {
            Role role = Role.builder()
                    .name(name)
                    .description(description)
                    .permissions(new HashSet<>(permissions))
                    .build();
            return roleRepository.save(role);
        });
    }

    private void createUserIfNotFound(String fullName, String email, String password, Role role) {
        if (!userRepository.existsByEmail(email)) {
            User user = User.builder()
                    .fullName(fullName)
                    .email(email)
                    .passwordHash(password) // For now just simple text or {noop}123456
                    .role(role)
                    .build();
            userRepository.save(user);
        }
    }

    private Product createSimpleProductIfNotFound(String name, String sku, String priceStr, int minStock) {
        return productRepository.findBySku(sku).orElseGet(() -> {
            SimpleProduct product = SimpleProduct.builder()
                    .name(name)
                    .sku(sku)
                    .price(new BigDecimal(priceStr))
                    .minimumStockLevel(minStock)
                    .build();
            return productRepository.save(product);
        });
    }

    private Product createCompositeProductIfNotFound(String name, String sku, String priceStr, int minStock) {
        return productRepository.findBySku(sku).orElseGet(() -> {
            CompositeProduct product = CompositeProduct.builder()
                    .name(name)
                    .sku(sku)
                    .price(new BigDecimal(priceStr))
                    .minimumStockLevel(minStock)
                    .build();
            return productRepository.save(product);
        });
    }

    private void createStockIfNotFound(Product product, int quantity) {
        if (stockRepository.findByProductId(product.getId()).isEmpty()) {
            Stock stock = Stock.builder()
                    .product(product)
                    .quantity(quantity)
                    .build();
            stockRepository.save(stock);
        }
    }
}
