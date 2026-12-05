package com.lalithajewelers.service;

import com.lalithajewelers.dto.ContactRequestDTO;

/**
 * ================================================================
 * SERVICE LAYER (interface) — ContactService
 * ================================================================
 */
public interface ContactService {
    void submitMessage(ContactRequestDTO dto);
}
