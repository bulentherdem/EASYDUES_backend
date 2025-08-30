package com.easyapps.easydues.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.persistence.*;

import org.hibernate.annotations.Where;

import com.easyapps.easydues.model.enums.Role;
import java.time.Instant;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true) 
@Entity(name = "t_user")
@Table(name = "t_user")
@Where(clause = "rec_status <> 3")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rec_status", nullable = false)
    private byte recStatusCode;

    @Column(name = "full_name", nullable = false, length = 100)  
    private String fullName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "phone_number1", length = 20)
    private String phoneNumber1;

    @Column(name = "phone_number2", length = 20)
    private String phoneNumber2;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", nullable = false)
    private Role userType;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "last_login_at")
    private Instant lastLoginAt;

    @Column(name = "activation_token")
    private String activationToken;
    
    @Column(name = "reset_token")
    private String resetToken;

    @Column(name = "reset_token_expiry")
    private LocalDateTime resetTokenExpiry;    
    
    @Transient
    private String token;

    
 }
