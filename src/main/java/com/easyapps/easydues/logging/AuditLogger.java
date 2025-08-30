package com.easyapps.easydues.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.easyapps.easydues.logging.enums.AuditAction;
import com.easyapps.easydues.model.enums.Role;

@Component
public class AuditLogger {

	private static final Logger logger = LoggerFactory.getLogger("AUDIT_LOGGER");

    public void log(Role role, AuditAction action, String details) {
        logger.info("User [{}] - Action [{}] - Details: {}", role, action.name(), details);
    }
}


