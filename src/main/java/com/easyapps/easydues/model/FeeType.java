package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

import org.hibernate.annotations.Where;

import com.easyapps.easydues.model.enums.ApartmentOccupantType;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_fee_type")
@Where(clause = "rec_status <> 3")
public class FeeType extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "occupant_type", nullable = false, length = 10)
    private ApartmentOccupantType occupantType;    
}
