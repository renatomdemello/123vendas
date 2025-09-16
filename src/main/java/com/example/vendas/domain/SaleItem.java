package com.example.vendas.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private ExternalIdentity product;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal discountAmount = BigDecimal.ZERO;

    private BigDecimal totalAmount;

    public void calculateTotals() {
        if (unitPrice == null || quantity == null) return;
        totalAmount = unitPrice.multiply(BigDecimal.valueOf(quantity)).subtract(discountAmount == null ? BigDecimal.ZERO : discountAmount);
    }
}
