package com.example.vendas.service;

import com.example.vendas.domain.Sale;
import com.example.vendas.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SaleService {
    private final SaleRepository repository;
    private final SaleDomainService domainService;

    public SaleService(SaleRepository repository, SaleDomainService domainService) {
        this.repository = repository;
        this.domainService = domainService;
    }

    public Sale create(Sale sale) {
        if (sale.getSaleDate() == null) sale.setSaleDate(OffsetDateTime.now());
        domainService.applyBusinessRules(sale);
        if (sale.getSaleNumber() == null || sale.getSaleNumber().isBlank()) {
            sale.setSaleNumber("S-" + System.currentTimeMillis());
        }
        Sale saved = repository.save(sale);
        // Publish event (just log)
        System.out.println("{"event":"CompraEfetuada","saleNumber":"" + saved.getSaleNumber() + ""}");
        return saved;
    }

    public Sale update(Long id, Sale sale) {
        Optional<Sale> existing = repository.findById(id);
        if (existing.isEmpty()) throw new IllegalArgumentException("Sale not found");
        Sale s = existing.get();
        s.setCustomer(sale.getCustomer());
        s.setBranch(sale.getBranch());
        s.setItems(sale.getItems());
        s.setSaleDate(sale.getSaleDate());
        domainService.applyBusinessRules(s);
        Sale saved = repository.save(s);
        System.out.println("{"event":"CompraAlterada","saleNumber":"" + saved.getSaleNumber() + ""}");
        return saved;
    }

    public void cancel(Long id) {
        Sale s = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Sale not found"));
        s.setCanceled(true);
        repository.save(s);
        System.out.println("{"event":"CompraCancelada","saleNumber":"" + s.getSaleNumber() + ""}");
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Sale get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Sale not found"));
    }

    public List<Sale> list() {
        return repository.findAll();
    }
}
