package com.lalithajewelers.exception;

/** Thrown when a requested product/category/etc doesn't exist in the DB. */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
