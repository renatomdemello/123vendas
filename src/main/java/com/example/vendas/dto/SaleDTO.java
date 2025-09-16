package com.example.vendas.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class SaleDTO {
    private Long id;
    private String saleNumber;
    private OffsetDateTime saleDate;
    private ExternalIdentityDTO customer;
    private ExternalIdentityDTO branch;
    private List<SaleItemDTO> items;
    private BigDecimal total;
    private boolean canceled;

    @Data
    public static class ExternalIdentityDTO {
        private String id;
        private String name;
    }

    @Data
    public static class SaleItemDTO {
        private Long id;
        private ExternalIdentityDTO product;
        private Integer quantity;
        private BigDecimal unitPrice;
        private BigDecimal discountAmount;
        private BigDecimal totalAmount;
    }
}
