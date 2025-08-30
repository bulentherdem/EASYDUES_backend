package com.easyapps.easydues.model;

import java.time.Instant;

public interface AuditableEntity {
    void setChangedAt(Instant changedAt);
    void setChangedBy(String changedBy);
}