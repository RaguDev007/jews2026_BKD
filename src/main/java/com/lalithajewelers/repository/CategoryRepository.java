package com.lalithajewelers.repository;

import com.lalithajewelers.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * ================================================================
 * REPOSITORY LAYER — CategoryRepository
 * ----------------------------------------------------------------
 * Spring Data JPA auto-implements this interface at runtime.
 * We only declare the extra "finder" methods we need beyond the
 * built-in save/findAll/findById/delete that JpaRepository gives us.
 * ================================================================
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findBySlug(String slug);

    boolean existsBySlug(String slug);
}
