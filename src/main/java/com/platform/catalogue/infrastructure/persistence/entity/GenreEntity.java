package com.platform.catalogue.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "genres")
public class GenreEntity {

    @Id
    private String id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    public GenreEntity() {}

    public GenreEntity(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}