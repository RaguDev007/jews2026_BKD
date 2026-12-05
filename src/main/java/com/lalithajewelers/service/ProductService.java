package com.lalithajewelers.service;

import com.lalithajewelers.dto.ProductRequestDTO;
import com.lalithajewelers.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

/**
 * ================================================================
 * SERVICE LAYER (interface) — ProductService
 * ================================================================
 */
public interface ProductService {

    // ---- Public storefront ----
    Page<ProductResponseDTO> getCatalogue(String metalType, Long categoryId, String search, int page, int size);
    Page<ProductResponseDTO> getFeaturedProducts(int page, int size);
    ProductResponseDTO getProductBySlug(String slug);

    // ---- Admin panel ----
    ProductResponseDTO createProduct(ProductRequestDTO dto, List<MultipartFile> images);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
    void addImagesToProduct(Long productId, List<MultipartFile> images);
    void deleteImage(Long imageId);
    void deleteProduct(Long id);
}
