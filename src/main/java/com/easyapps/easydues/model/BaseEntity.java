package com.easyapps.easydues.model;

import java.time.Instant;
import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;

@MappedSuperclass
public abstract class BaseEntity implements AuditableEntity {

    @Column(name = "created_by", length = 100, updatable = false)
    private String createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "changed_by", length = 100)
    private String changedBy;

    @Column(name = "changed_at")
    private Instant changedAt;

    // Getter ve Setter metodları

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public String getChangedBy() { return changedBy; }

    @Override
    public void setChangedAt(Instant changedAt) { this.changedAt = changedAt; }
    @Override
    public void setChangedBy(String changedBy) { this.changedBy = changedBy; }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now(); 
    }
}
