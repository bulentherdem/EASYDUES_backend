package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_bulk_debt")
@Where(clause = "rec_status <> 3")
public class BulkDebt extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fee_type_id", nullable = false)
    private FeeType feeType;

    @Column(name = "amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", length = 5, nullable = false)
    private String currency;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "month", nullable = false)
    private Integer month;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;
    
    @OneToMany(mappedBy = "bulkDebt", cascade = CascadeType.ALL)
    private List<UnitOwnerDebt> ownerDebts = new ArrayList<>();

    @OneToMany(mappedBy = "bulkDebt", cascade = CascadeType.ALL)
    private List<UnitTenantDebt> tenantDebts = new ArrayList<>();

    // Yeni alan: borçlandırılan daireler
    @Column(name = "unit_numbers", length = 500)
    private String unitNumbers; // Virgülle ayrılmış daire ID’leri
}
