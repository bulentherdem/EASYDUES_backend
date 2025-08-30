package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;

import org.hibernate.annotations.Where;


@Data
@Entity
@Table(name = "t_unit")
@NamedEntityGraph(
    name = "Unit.withOwnersAndTenants",
    attributeNodes = {
        @NamedAttributeNode("owners"),
        @NamedAttributeNode("tenants")
    }
)
// equals ve hashCode sadece id ile yapılacak
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
@ToString(onlyExplicitlyIncluded = true, callSuper = true)
@Where(clause = "rec_status <> 3")
public class Unit extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include  // sadece id dahil
    @ToString.Include
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;
     
    @Column(name = "unit_number", nullable = false)
    private Integer unitNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;

    @Column(name = "total_debt", precision = 12, scale = 2)
    private BigDecimal totalDebt;

    @Column(name = "total_payment", precision = 12, scale = 2)
    private BigDecimal totalPayment;

    @OneToMany(mappedBy = "unit", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UnitOwner> owners = new HashSet<>();

    @OneToMany(mappedBy = "unit", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UnitTenant> tenants = new HashSet<>();
}
