package com.example.vendas.controller;

import com.example.vendas.dto.SaleDTO;
import com.example.vendas.mapper.SaleMapper;
import com.example.vendas.domain.Sale;
import com.example.vendas.service.SaleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sales")
public class SaleController {
    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<SaleDTO> create(@RequestBody SaleDTO dto) {
        Sale entity = SaleMapper.toEntity(dto);
        Sale created = service.create(entity);
        return ResponseEntity.created(URI.create("/api/sales/" + created.getId())).body(SaleMapper.toDto(created));
    }

    @GetMapping
    public List<SaleDTO> list() {
        return service.list().stream().map(SaleMapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public SaleDTO get(@PathVariable Long id) {
        return SaleMapper.toDto(service.get(id));
    }

    @PutMapping("/{id}")
    public SaleDTO update(@PathVariable Long id, @RequestBody SaleDTO dto) {
        Sale entity = SaleMapper.toEntity(dto);
        return SaleMapper.toDto(service.update(id, entity));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
