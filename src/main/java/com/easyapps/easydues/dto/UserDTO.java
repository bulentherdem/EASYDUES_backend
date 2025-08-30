package com.easyapps.easydues.dto;

import com.easyapps.easydues.model.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDTO {
    private Long id;
    private String fullName;
    private String email;
    private String primaryPhone;     // phoneNumber1
    private String secondaryPhone;   // phoneNumber2
    private Role role;               // userType
    private Instant loginTime;       // lastLoginAt
    private String token;        // token
}
