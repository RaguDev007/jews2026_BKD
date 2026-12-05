package com.lalithajewelers.repository;

import com.lalithajewelers.entity.Category;
import com.lalithajewelers.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * ================================================================
 * REPOSITORY LAYER — ProductRepository
 * ----------------------------------------------------------------
 * Handles all direct database queries for products, including the
 * catalogue filter (by metal type / category) used on the
 * storefront's "Products" page.
 * ================================================================
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySlug(String slug);

    // Powers the catalogue filter dropdown / tabs (Gold / Silver / Panchaloham)
    Page<Product> findByCategory_MetalTypeAndIsActiveTrue(Category.MetalType metalType, Pageable pageable);

    // Powers "filter by specific category" (e.g. Panchaloham Rings)
    Page<Product> findByCategory_IdAndIsActiveTrue(Long categoryId, Pageable pageable);

    Page<Product> findByIsActiveTrue(Pageable pageable);

    // Home page "Featured Collection" rail
    Page<Product> findByIsFeaturedTrueAndIsActiveTrue(Pageable pageable);

    // Search bar (simple LIKE match against the product name)
    Page<Product> findByNameContainingIgnoreCaseAndIsActiveTrue(String keyword, Pageable pageable);
}
