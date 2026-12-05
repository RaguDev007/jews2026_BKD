package com.lalithajewelers.repository;

import com.lalithajewelers.entity.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * ================================================================
 * REPOSITORY LAYER — ProductImageRepository
 * ================================================================
 */
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProduct_IdOrderByDisplayOrderAsc(Long productId);
}
