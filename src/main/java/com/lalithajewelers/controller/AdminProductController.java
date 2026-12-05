package com.lalithajewelers.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lalithajewelers.dto.ProductRequestDTO;
import com.lalithajewelers.dto.ProductResponseDTO;
import com.lalithajewelers.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * ================================================================
 * CONTROLLER LAYER — AdminProductController
 * ----------------------------------------------------------------
 * Protected by SecurityConfig (/api/admin/** requires a valid JWT).
 *
 * STEP-BY-STEP for "Add Product" in the admin panel:
 *   1) Admin fills the product form (name, price, weight, etc.)
 *      and OPTIONALLY selects one or more photos.
 *   2) React sends it as multipart/form-data: a "product" JSON part
 *      + zero or more "images" file parts.
 *   3) We parse the JSON part into ProductRequestDTO, validate it,
 *      and pass the raw files down to the service layer, which in
 *      turn validates each image's size/type before saving.
 *   4) Any oversized/invalid image throws a clean error the panel
 *      shows immediately, without saving a broken product.
 * ================================================================
 */
@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
public class AdminProductController {

    private final ProductService productService;
    private final ObjectMapper objectMapper;

    // POST /api/admin/products  (multipart/form-data: "product" JSON part + optional "images" files)
    @PostMapping(consumes = "multipart/form-data")
    public ProductResponseDTO createProduct(
            @RequestParam("product") String productJson,
            @RequestParam(value = "images", required = false) List<MultipartFile> images
    ) throws Exception {
        // STEP 1: manually parse the JSON string part into our validated DTO
        ProductRequestDTO dto = objectMapper.readValue(productJson, ProductRequestDTO.class);

        // STEP 2: images are OPTIONAL — default to an empty list if none attached
        List<MultipartFile> fileList = images != null ? images : new ArrayList<>();

        // STEP 3: delegate everything else to the service layer
        return productService.createProduct(dto, fileList);
    }

    // PUT /api/admin/products/5  -> edit text fields only (use the endpoint below to add more photos)
    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO dto) {
        return productService.updateProduct(id, dto);
    }

    // POST /api/admin/products/5/images -> add more photos to an existing product later
    @PostMapping(value = "/{id}/images", consumes = "multipart/form-data")
    public void addImages(@PathVariable Long id, @RequestParam("images") List<MultipartFile> images) {
        productService.addImagesToProduct(id, images);
    }

    // DELETE /api/admin/products/images/9 -> remove one photo from the gallery
    @DeleteMapping("/images/{imageId}")
    public void deleteImage(@PathVariable Long imageId) {
        productService.deleteImage(imageId);
    }

    // DELETE /api/admin/products/5 -> remove the whole product + its photos
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
