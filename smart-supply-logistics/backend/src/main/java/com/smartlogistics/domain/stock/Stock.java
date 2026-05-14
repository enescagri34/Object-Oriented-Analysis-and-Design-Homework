package com.smartlogistics.domain.stock;

import com.smartlogistics.domain.product.Product;
import com.smartlogistics.exception.BusinessException;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stocks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "product")
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;

    @Column(nullable = false)
    private int quantity;

    @OneToMany(mappedBy = "stock", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<StockMovement> movements = new ArrayList<>();

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public void increase(int amount) {
        if (amount <= 0) {
            throw new BusinessException("Artış miktarı sıfırdan büyük olmalıdır.");
        }
        this.quantity += amount;
    }

    public void decrease(int amount) {
        if (amount <= 0) {
            throw new BusinessException("Azalış miktarı sıfırdan büyük olmalıdır.");
        }
        if (this.quantity - amount < 0) {
            throw new BusinessException("Stok miktarı yetersiz. Negatife düşemez.");
        }
        this.quantity -= amount;
    }

    public boolean isBelowThreshold() {
        if (product != null) {
            return quantity < product.getMinimumStockLevel();
        }
        return false;
    }
}
