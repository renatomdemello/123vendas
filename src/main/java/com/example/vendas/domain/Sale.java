package com.example.vendas.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String saleNumber;

    private OffsetDateTime saleDate;

    @Embedded
    private ExternalIdentity customer;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name="id", column=@Column(name="branch_id")),
        @AttributeOverride(name="name", column=@Column(name="branch_name"))
    })
    private ExternalIdentity branch;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SaleItem> items = new ArrayList<>();

    private BigDecimal total;

    private boolean canceled;
}
