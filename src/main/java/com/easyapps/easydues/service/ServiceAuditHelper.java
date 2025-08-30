package com.easyapps.easydues.service;

import com.easyapps.easydues.model.AuditableEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class ServiceAuditHelper {

    public void setChangedFields(AuditableEntity entity) {
        entity.setChangedAt(Instant.now());

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            entity.setChangedBy(authentication.getName());
        } else {
            entity.setChangedBy("SYSTEM");
        }
    }
}