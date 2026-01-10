package com.cricket.commons;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.OffsetDateTime;

@MappedSuperclass
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class AuditableEntity extends KeyedEntity {

    @Column(updatable = false)
    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;

    @PreUpdate
    void updateAuditData() {
        this.updatedAt = OffsetDateTime.now();
    }

    @PrePersist
    void setAuditData() {
        OffsetDateTime now = OffsetDateTime.now();
        if (this.createdAt == null) {
            this.createdAt = now;
        }
        this.updatedAt = now;
    }
}
