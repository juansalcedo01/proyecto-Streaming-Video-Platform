package com.platform.adminroles.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "audit_logs")
public class AuditLogEntity {
    @Id
    private String id;
    @Column(name = "admin_user_id", nullable = false, length = 36)
    private String adminUserId;
    @Column(nullable = false, length = 100)
    private String action;
    @Column(name = "resource_type", nullable = false, length = 50)
    private String resourceType;
    @Column(name = "resource_id", length = 64)
    private String resourceId;
    @Column(columnDefinition = "TEXT")
    private String details;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public AuditLogEntity() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAdminUserId() { return adminUserId; }
    public void setAdminUserId(String adminUserId) { this.adminUserId = adminUserId; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getResourceType() { return resourceType; }
    public void setResourceType(String resourceType) { this.resourceType = resourceType; }
    public String getResourceId() { return resourceId; }
    public void setResourceId(String resourceId) { this.resourceId = resourceId; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}