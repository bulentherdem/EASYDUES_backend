package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "t_apartment")
@Table(name = "t_apartment")
@Where(clause = "rec_status <> 3")
public class Apartment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "block_name", length = 50)
    private String blockName;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "country_code", length = 2, nullable = false)
    private String countryCode;

    @Column(name = "currency", length = 3, nullable = false)
    private String currency;

    @Column(name = "number_of_units", nullable = false)
    private Integer numberOfUnits;

    @Column(name = "total_dues_amount", precision = 12, scale = 2)
    private BigDecimal totalDuesAmount;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;
    
    
}

