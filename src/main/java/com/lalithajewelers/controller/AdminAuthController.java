package com.lalithajewelers.controller;

import com.lalithajewelers.dto.AdminLoginRequestDTO;
import com.lalithajewelers.dto.JwtResponseDTO;
import com.lalithajewelers.service.AdminAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * ================================================================
 * CONTROLLER LAYER — AdminAuthController
 * ----------------------------------------------------------------
 * The ONLY open door into the admin area: POST username+password,
 * get back a JWT. That token must then be sent as
 * "Authorization: Bearer <token>" on every other /api/admin/** call.
 * ================================================================
 */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminAuthController {

    private final AdminAuthService adminAuthService;

    // POST /api/admin/login  { "username": "prabhas", "password": "..." }
    @PostMapping("/login")
    public JwtResponseDTO login(@Valid @RequestBody AdminLoginRequestDTO request) {
        return adminAuthService.login(request);
    }
}
