package com.habittracker.entity;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Admin {
    private Long id;
    private String username;
    private String password;
    private String role;        // ADMIN / SUPER
    private LocalDateTime createdAt;

    public void setId(Long id) { this.id = id; }

    public void setUsername(String username) { this.username = username; }

    public void setPassword(String password) { this.password = password; }

    public void setRole(String role) { this.role = role; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}