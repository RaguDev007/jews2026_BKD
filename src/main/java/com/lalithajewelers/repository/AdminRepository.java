package com.lalithajewelers.repository;

import com.lalithajewelers.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * ================================================================
 * REPOSITORY LAYER — AdminRepository
 * ================================================================
 */
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByUsername(String username);
}
