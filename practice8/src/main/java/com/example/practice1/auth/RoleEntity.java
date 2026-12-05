package com.example.practice1.auth;

import jakarta.persistence.*;

@Entity @Table(name = "roles")
public class RoleEntity {
    @Id private Long id;
    @Column(nullable = false, unique = true) private String name;

    protected RoleEntity() {}
    public Long getId() { return id; }
    public String getName() { return name; }
}
