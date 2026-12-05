package com.lalithajewelers.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * ================================================================
 * SERVICE LAYER (interface) — FileStorageService
 * ----------------------------------------------------------------
 * Handles physically saving product images to disk (or later, to
 * cloud storage like S3 — only this class would need to change).
 * ================================================================
 */
public interface FileStorageService {
    /** Validates + stores the file, returns the public URL to save on ProductImage. */
    String storeProductImage(MultipartFile file);
    void deleteProductImage(String imageUrl);
}
