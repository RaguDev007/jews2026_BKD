package com.lalithajewelers.service.impl;

import com.lalithajewelers.dto.ContactRequestDTO;
import com.lalithajewelers.entity.ContactMessage;
import com.lalithajewelers.repository.ContactMessageRepository;
import com.lalithajewelers.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * ================================================================
 * SERVICE LAYER (impl) — ContactServiceImpl
 * ================================================================
 */
@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactMessageRepository contactMessageRepository;

    @Override
    public void submitMessage(ContactRequestDTO dto) {
        ContactMessage message = ContactMessage.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .message(dto.getMessage())
                .build();
        contactMessageRepository.save(message);
        // NOTE: plug an email-notification call here (e.g. to owner Prabhas)
        // once an SMTP provider / SES / SendGrid key is available.
    }
}
