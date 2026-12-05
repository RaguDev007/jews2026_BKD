package com.lalithajewelers.exception;

/** Thrown when an uploaded file isn't a real image (jpg/png/webp). */
public class InvalidFileTypeException extends RuntimeException {
    public InvalidFileTypeException(String message) {
        super(message);
    }
}
