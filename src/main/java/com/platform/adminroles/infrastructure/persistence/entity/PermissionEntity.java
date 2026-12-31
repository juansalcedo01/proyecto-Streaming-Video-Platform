package com.platform.adminroles.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "permissions")
public class PermissionEntity {
    @Id
    private String id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    private String description;

    public PermissionEntity() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}