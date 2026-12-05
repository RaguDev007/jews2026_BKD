package com.lalithajewelers.service;

import com.lalithajewelers.dto.AdminLoginRequestDTO;
import com.lalithajewelers.dto.JwtResponseDTO;

/**
 * ================================================================
 * SERVICE LAYER (interface) — AdminAuthService
 * ================================================================
 */
public interface AdminAuthService {
    JwtResponseDTO login(AdminLoginRequestDTO request);
}
