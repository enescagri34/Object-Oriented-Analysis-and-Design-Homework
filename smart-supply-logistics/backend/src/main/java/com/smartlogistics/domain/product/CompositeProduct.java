package com.smartlogistics.domain.product;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.smartlogistics.exception.BusinessException;

@Entity
@DiscriminatorValue("COMPOSITE")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class CompositeProduct extends Product {

    @OneToMany(mappedBy = "compositeProduct", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ProductComponent> components = new ArrayList<>();

    public void addComponent(Product product, int quantity) {
        if (product == null) {
            throw new BusinessException("Bileşen ürün boş olamaz.");
        }

        if (quantity <= 0) {
            throw new BusinessException("Bileşen miktarı sıfırdan büyük olmalıdır.");
        }

        if (this.components == null) {
            this.components = new ArrayList<>();
        }
        ProductComponent component = ProductComponent.builder()
                .compositeProduct(this)
                .product(product)
                .quantity(quantity)
                .build();
        this.components.add(component);
    }

    @Override
    public BigDecimal calculatePrice() {
        if (components == null || components.isEmpty()) {
            return getPrice() != null ? getPrice() : BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;

        for (ProductComponent component : components) {
            if (component.getProduct() != null && component.getQuantity() > 0) {
                BigDecimal componentPrice = component.getProduct().calculatePrice();
                if (componentPrice != null) {
                    total = total.add(componentPrice.multiply(BigDecimal.valueOf(component.getQuantity())));
                }
            }
        }

        return total;
    }
}
