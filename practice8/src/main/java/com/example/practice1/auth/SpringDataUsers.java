package com.example.practice1.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SpringDataUsers extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
}