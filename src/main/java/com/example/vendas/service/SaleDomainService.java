package com.example.vendas.service;

import com.example.vendas.domain.Sale;
import com.example.vendas.domain.SaleItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Objects;

@Service
public class SaleDomainService {

    public void applyBusinessRules(Sale sale) {
        if (sale.getItems() == null) return;
        BigDecimal total = BigDecimal.ZERO;
        for (SaleItem item : sale.getItems()) {
            validateQuantity(item);
            applyDiscountToItem(item);
            item.calculateTotals();
            total = total.add(item.getTotalAmount() == null ? BigDecimal.ZERO : item.getTotalAmount());
        }
        sale.setTotal(total);
    }

    private void validateQuantity(SaleItem item) {
        if (item.getQuantity() == null) throw new IllegalArgumentException("Quantity is required");
        if (item.getQuantity() > 20) {
            throw new IllegalArgumentException("Cannot sell more than 20 items of the same product");
        }
    }

    private void applyDiscountToItem(SaleItem item) {
        int q = item.getQuantity() == null ? 0 : item.getQuantity();
        BigDecimal unit = item.getUnitPrice() == null ? BigDecimal.ZERO : item.getUnitPrice();
        BigDecimal discount = BigDecimal.ZERO;
        if (q > 4 && q < 10) {
            discount = unit.multiply(BigDecimal.valueOf(q)).multiply(BigDecimal.valueOf(0.10));
        } else if (q >= 10 && q <= 20) {
            discount = unit.multiply(BigDecimal.valueOf(q)).multiply(BigDecimal.valueOf(0.20));
        } else {
            discount = BigDecimal.ZERO;
        }
        item.setDiscountAmount(discount);
    }
}
