package com.example.vendas.mapper;

import com.example.vendas.domain.ExternalIdentity;
import com.example.vendas.domain.Sale;
import com.example.vendas.domain.SaleItem;
import com.example.vendas.dto.SaleDTO;

import java.util.stream.Collectors;

public class SaleMapper {
    public static SaleDTO toDto(Sale s) {
        if (s == null) return null;
        SaleDTO dto = new SaleDTO();
        dto.setId(s.getId());
        dto.setSaleNumber(s.getSaleNumber());
        dto.setSaleDate(s.getSaleDate());
        dto.setCustomer(toExtDto(s.getCustomer()));
        dto.setBranch(toExtDto(s.getBranch()));
        dto.setItems(s.getItems() == null ? null : s.getItems().stream().map(i -> {
            SaleDTO.SaleItemDTO it = new SaleDTO.SaleItemDTO();
            it.setId(i.getId());
            it.setProduct(toExtDto(i.getProduct()));
            it.setQuantity(i.getQuantity());
            it.setUnitPrice(i.getUnitPrice());
            it.setDiscountAmount(i.getDiscountAmount());
            it.setTotalAmount(i.getTotalAmount());
            return it;
        }).collect(Collectors.toList()));
        dto.setTotal(s.getTotal());
        dto.setCanceled(s.isCanceled());
        return dto;
    }

    public static Sale toEntity(SaleDTO dto) {
        if (dto == null) return null;
        Sale s = new Sale();
        s.setId(dto.getId());
        s.setSaleNumber(dto.getSaleNumber());
        s.setSaleDate(dto.getSaleDate());
        s.setCustomer(toExt(dto.getCustomer()));
        s.setBranch(toExt(dto.getBranch()));
        if (dto.getItems() != null) {
            s.setItems(dto.getItems().stream().map(i -> {
                SaleItem it = new SaleItem();
                it.setId(i.getId());
                it.setProduct(toExt(i.getProduct()));
                it.setQuantity(i.getQuantity());
                it.setUnitPrice(i.getUnitPrice());
                it.setDiscountAmount(i.getDiscountAmount());
                it.calculateTotals();
                return it;
            }).collect(Collectors.toList()));
        }
        s.setTotal(dto.getTotal());
        s.setCanceled(dto.isCanceled());
        return s;
    }

    private static SaleDTO.ExternalIdentityDTO toExtDto(ExternalIdentity e) {
        if (e == null) return null;
        SaleDTO.ExternalIdentityDTO dto = new SaleDTO.ExternalIdentityDTO();
        dto.setId(e.getId());
        dto.setName(e.getName());
        return dto;
    }

    private static ExternalIdentity toExt(SaleDTO.ExternalIdentityDTO dto) {
        if (dto == null) return null;
        return new ExternalIdentity(dto.getId(), dto.getName());
    }
}
