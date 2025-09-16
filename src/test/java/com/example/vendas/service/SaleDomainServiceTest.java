package com.example.vendas.service;

import com.example.vendas.domain.ExternalIdentity;
import com.example.vendas.domain.Sale;
import com.example.vendas.domain.SaleItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public class SaleDomainServiceTest {

    private final SaleDomainService domain = new SaleDomainService();

    @Test
    public void testNoDiscountUnder4() {
        Sale s = Sale.builder().saleDate(OffsetDateTime.now()).customer(new ExternalIdentity("c1","Client"))
                .branch(new ExternalIdentity("b1","Branch"))
                .items(List.of(SaleItem.builder().product(new ExternalIdentity("p1","P")).quantity(3).unitPrice(BigDecimal.valueOf(10)).build()))
                .build();
        domain.applyBusinessRules(s);
        Assertions.assertEquals(30, s.getTotal().intValue());
    }

    @Test
    public void test10PercentBetween5And9() {
        Sale s = Sale.builder().saleDate(OffsetDateTime.now()).customer(new ExternalIdentity("c1","Client"))
                .branch(new ExternalIdentity("b1","Branch"))
                .items(List.of(SaleItem.builder().product(new ExternalIdentity("p1","P")).quantity(5).unitPrice(BigDecimal.valueOf(10)).build()))
                .build();
        domain.applyBusinessRules(s);
        // 5 * 10 = 50 - 10% = 45
        Assertions.assertEquals(45, s.getTotal().intValue());
    }

    @Test
    public void test20PercentBetween10And20() {
        Sale s = Sale.builder().saleDate(OffsetDateTime.now()).customer(new ExternalIdentity("c1","Client"))
                .branch(new ExternalIdentity("b1","Branch"))
                .items(List.of(SaleItem.builder().product(new ExternalIdentity("p1","P")).quantity(10).unitPrice(BigDecimal.valueOf(10)).build()))
                .build();
        domain.applyBusinessRules(s);
        // 100 - 20% = 80
        Assertions.assertEquals(80, s.getTotal().intValue());
    }

    @Test
    public void testCannotSellMoreThan20() {
        Sale s = Sale.builder().saleDate(OffsetDateTime.now()).customer(new ExternalIdentity("c1","Client"))
                .branch(new ExternalIdentity("b1","Branch"))
                .items(List.of(SaleItem.builder().product(new ExternalIdentity("p1","P")).quantity(21).unitPrice(BigDecimal.valueOf(10)).build()))
                .build();
        Assertions.assertThrows(IllegalArgumentException.class, () -> domain.applyBusinessRules(s));
    }
}
