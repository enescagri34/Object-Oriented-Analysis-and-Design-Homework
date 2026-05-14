package com.smartlogistics.domain.product;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("SIMPLE")
@NoArgsConstructor
@SuperBuilder
public class SimpleProduct extends Product {

    @Override
    public BigDecimal calculatePrice() {
        return getPrice() != null ? getPrice() : BigDecimal.ZERO;
    }
}
