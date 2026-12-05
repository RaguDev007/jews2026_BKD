package com.lalithajewelers.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ================================================================
 * ENTITY LAYER — MetalRate
 * ----------------------------------------------------------------
 * Stores today's Telangana market rate for Gold & Silver so the
 * "Today's Rate" page can display it neatly. Admin updates this
 * (manually, or later via an automated rate-feed job).
 * We keep history by inserting a new row each time rates change,
 * and always show the latest row per metal on the storefront.
 * ================================================================
 */
@Entity
@Table(name = "metal_rates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetalRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetalType metalType; // GOLD_22K, GOLD_24K, SILVER

    // Rate per gram, in INR
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal ratePerGram;

    @Column(nullable = false, length = 60)
    private String market; // e.g. "Telangana / Hyderabad Bullion Market"

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    protected void touch() {
        updatedAt = LocalDateTime.now();
    }

    public enum MetalType {
        GOLD_22K, GOLD_24K, SILVER
    }
}
