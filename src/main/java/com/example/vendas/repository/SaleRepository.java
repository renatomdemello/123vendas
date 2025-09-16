package com.example.vendas.repository;

import com.example.vendas.domain.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    boolean existsBySaleNumber(String saleNumber);
}
