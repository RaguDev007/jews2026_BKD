package com.lalithajewelers.service.impl;

import com.lalithajewelers.dto.AdminLoginRequestDTO;
import com.lalithajewelers.dto.JwtResponseDTO;
import com.lalithajewelers.entity.Admin;
import com.lalithajewelers.repository.AdminRepository;
import com.lalithajewelers.security.JwtUtil;
import com.lalithajewelers.service.AdminAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * ================================================================
 * SERVICE LAYER (impl) — AdminAuthServiceImpl
 * ----------------------------------------------------------------
 * STEP 1: look up the admin by username
 * STEP 2: compare the submitted password against the stored BCrypt
 *         hash (never compare plain text!)
 * STEP 3: if correct, issue a signed JWT the panel will attach to
 *         every subsequent request
 * ================================================================
 */
@Service
@RequiredArgsConstructor
public class AdminAuthServiceImpl implements AdminAuthService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public JwtResponseDTO login(AdminLoginRequestDTO request) {
        Admin admin = adminRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!admin.getIsActive() || !passwordEncoder.matches(request.getPassword(), admin.getPasswordHash())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(admin.getUsername());

        return JwtResponseDTO.builder()
                .token(token)
                .username(admin.getUsername())
                .fullName(admin.getFullName())
                .build();
    }
}
