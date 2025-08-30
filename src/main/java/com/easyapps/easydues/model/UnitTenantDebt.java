package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

import org.hibernate.annotations.Where;

@Data
@Entity
@Table(name = "t_unit_tenant_debt")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
@ToString(onlyExplicitlyIncluded = true, callSuper = true)
@Where(clause = "rec_status <> 3")
public class UnitTenantDebt extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_tenant_id", nullable = false)
    private UnitTenant unitTenant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fee_type_id", nullable = false)
    private FeeType feeType;

    @Column(name = "amount", nullable = false)
    private Long amount;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "month", nullable = false)
    private Integer month;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bulk_debt_id")
    private BulkDebt bulkDebt;    
}
