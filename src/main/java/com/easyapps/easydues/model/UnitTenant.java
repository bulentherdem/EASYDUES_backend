package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "t_unit_tenant")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
@ToString(onlyExplicitlyIncluded = true, callSuper = true)
@Where(clause = "rec_status <> 3")
public class UnitTenant extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include  // sadece id dahil
    @ToString.Include
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @Column(name = "full_name", length = 100)
    private String fullName;

    @Column(name = "email", length = 100)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id", nullable = false)
    private Unit unit;

    @Column(name = "move_in_date")
    private LocalDate moveInDate;
  
}
