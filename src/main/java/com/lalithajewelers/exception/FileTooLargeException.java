package com.lalithajewelers.exception;

/**
 * Thrown by ImageValidator when an admin tries to upload a photo that
 * exceeds our configured size limit (app.upload.max-size-mb).
 * Caught by GlobalExceptionHandler and turned into a friendly 400
 * response so the admin panel can show: "Image too large, max 5MB".
 */
public class FileTooLargeException extends RuntimeException {
    public FileTooLargeException(String message) {
        super(message);
    }
}
