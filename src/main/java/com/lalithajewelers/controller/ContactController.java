package com.lalithajewelers.controller;

import com.lalithajewelers.dto.ContactRequestDTO;
import com.lalithajewelers.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * ================================================================
 * CONTROLLER LAYER — ContactController
 * ----------------------------------------------------------------
 * Public "Contact Us" form submission endpoint.
 * ================================================================
 */
@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    // POST /api/contact -> saves the enquiry for the shop owner to review
    @PostMapping
    public void submit(@Valid @RequestBody ContactRequestDTO dto) {
        contactService.submitMessage(dto);
    }
}
