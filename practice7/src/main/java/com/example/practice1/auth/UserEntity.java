package com.example.practice1.auth;

import jakarta.persistence.*;
import java.util.Set;

@Entity @Table(name = "users")
public class UserEntity {
    @Id private Long id;
    @Column(nullable = false, unique = true) private String username;
    @Column(nullable = false) private String password;
    private boolean enabled;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<RoleEntity> roles;

    protected UserEntity() {}
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public boolean isEnabled() { return enabled; }
    public Set<RoleEntity> getRoles() { return roles; }
}
