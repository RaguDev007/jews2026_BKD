package com.lalithajewelers.repository;

import com.lalithajewelers.entity.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ================================================================
 * REPOSITORY LAYER — ContactMessageRepository
 * ================================================================
 */
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {
}
