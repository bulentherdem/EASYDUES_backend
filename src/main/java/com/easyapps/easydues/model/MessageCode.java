package com.easyapps.easydues.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity(name = "t_code_message")  // JPA entity mapped to the "t_code_message" table
@Table(
    name = "t_code_message"
   /* , uniqueConstraints = {
        // Unique constraint to ensure combination of lang and code is unique
        @UniqueConstraint(name = "idx_code_message_LangCode", columnNames = {"lang", "code"})
    }*/
)
public class MessageCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generated primary key
    private Long id;

    @Column(name = "lang", nullable = false) // Language code, e.g., "en", "tr"
    private String lang;

    @Column(name = "code", nullable = false) // Message code key, e.g., "USER_REGISTRATION_SUCCESS"
    private String code;

    @Column(name = "message", nullable = false, unique = false) // Actual localized message text
    private String message;
}
