package com.lalithajewelers.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * ================================================================
 * ENTITY LAYER — Admin
 * ----------------------------------------------------------------
 * Shop-staff login (e.g. Prabhas). Separate from customer accounts
 * on purpose — admins log in with a username + strong password,
 * never through Google OAuth2, for tighter control over the panel
 * that adds/edits products and rates.
 * ================================================================
 */
@Entity
@Table(name = "admins")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String username;

    // BCrypt-hashed — never store plain text passwords.
    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false)
    private Boolean isActive;
}
