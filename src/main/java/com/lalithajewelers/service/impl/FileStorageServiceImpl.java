package com.lalithajewelers.service.impl;

import com.lalithajewelers.service.FileStorageService;
import com.lalithajewelers.util.ImageValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * ================================================================
 * SERVICE LAYER (impl) — FileStorageServiceImpl
 * ----------------------------------------------------------------
 * STEP-BY-STEP for every upload:
 *   1) Validate (size + type) via ImageValidator -> throws a clean
 *      error the admin panel can display if it fails.
 *   2) Generate a random, collision-proof filename (keeps the
 *      original extension so the browser still renders it).
 *   3) Save the raw bytes to disk under app.upload.dir.
 *   4) Return the PUBLIC URL path that gets stored on ProductImage
 *      and used directly as an <img src> on the frontend.
 * ================================================================
 */
@Service
@RequiredArgsConstructor
public class FileStorageServiceImpl implements FileStorageService {

    private final ImageValidator imageValidator;

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public String storeProductImage(MultipartFile file) {
        // STEP 1: validate size + type (throws FileTooLargeException / InvalidFileTypeException)
        imageValidator.validate(file);
        if (file == null || file.isEmpty()) {
            return null;
        }

        try {
            // STEP 2: make sure the target folder exists
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // STEP 3: build a unique filename so two admins uploading
            // "ring.jpg" at the same time never overwrite each other
            String originalName = file.getOriginalFilename();
            String extension = originalName != null && originalName.contains(".")
                    ? originalName.substring(originalName.lastIndexOf('.'))
                    : ".jpg";
            String uniqueFileName = UUID.randomUUID() + extension;

            // STEP 4: write the file to disk
            Path targetPath = uploadPath.resolve(uniqueFileName);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            // STEP 5: return the URL the frontend will use, e.g. /uploads/products/xyz.jpg
            return "/uploads/products/" + uniqueFileName;

        } catch (IOException e) {
            throw new RuntimeException("Failed to store image: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteProductImage(String imageUrl) {
        if (imageUrl == null) return;
        try {
            String fileName = imageUrl.substring(imageUrl.lastIndexOf('/') + 1);
            Files.deleteIfExists(Paths.get(uploadDir).resolve(fileName));
        } catch (IOException e) {
            // Non-fatal: log and move on, don't block the DB delete over a missing file
            System.err.println("Could not delete image file: " + e.getMessage());
        }
    }
}
