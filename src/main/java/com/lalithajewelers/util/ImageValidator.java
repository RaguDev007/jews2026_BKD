package com.lalithajewelers.util;

import com.lalithajewelers.exception.FileTooLargeException;
import com.lalithajewelers.exception.InvalidFileTypeException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

/**
 * ================================================================
 * UTIL LAYER — ImageValidator
 * ----------------------------------------------------------------
 * Central place for the "reject extremely large / wrong-type
 * images" rule requested for the admin panel. Called by
 * FileStorageServiceImpl BEFORE anything is written to disk.
 *
 * There are TWO layers of protection against oversized files:
 *   1) spring.servlet.multipart.max-file-size (application.properties)
 *      -> hard stops the request at the web layer.
 *   2) This class -> gives a precise, friendly error message back
 *      to the admin panel (e.g. exact MB size, allowed types).
 * ================================================================
 */
@Component
public class ImageValidator {

    @Value("${app.upload.max-size-mb:5}")
    private long maxSizeMb;

    private static final List<String> ALLOWED_TYPES =
            List.of("image/jpeg", "image/jpg", "image/png", "image/webp", "image/gif");

    public void validate(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return; // images are optional — nothing to validate
        }

        // STEP 1: check file size against our configured max (default 5MB)
        long maxBytes = maxSizeMb * 1024 * 1024;
        if (file.getSize() > maxBytes) {
            double actualMb = Math.round((file.getSize() / (1024.0 * 1024.0)) * 100.0) / 100.0;
            throw new FileTooLargeException(
                    "\"" + file.getOriginalFilename() + "\" is " + actualMb + "MB. " +
                    "Maximum allowed image size is " + maxSizeMb + "MB. Please compress and re-upload.");
        }

        // STEP 2: check the file is actually an image type we accept
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_TYPES.contains(contentType.toLowerCase())) {
            throw new InvalidFileTypeException(
                    "\"" + file.getOriginalFilename() + "\" is not a supported image format. " +
                    "Please upload JPG, PNG, WEBP or GIF.");
        }
    }
}
