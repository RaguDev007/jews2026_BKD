package com.lalithajewelers.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * ================================================================
 * ENTITY LAYER — Category
 * ----------------------------------------------------------------
 * Represents a product category used for catalogue filtering.
 * e.g. "Panchaloham Rings", "Gold Rings", "Silver Items",
 *      "Silver Anklets", "Gold Chains" etc.
 *
 * Admin creates/manages these; the storefront uses them to build
 * the "filter by category" sidebar on the Products page.
 * ================================================================
 */
@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // e.g. "Panchaloham Rings"
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // e.g. "panchaloham-rings" -> builds clean SEO friendly URLs like /products/panchaloham-rings
    @Column(nullable = false, unique = true, length = 100)
    private String slug;

    // Top-level metal grouping — drives the storefront's main filter tabs.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetalType metalType;

    @Column(length = 255)
    private String description;

    public enum MetalType {
        GOLD, SILVER, PANCHALOHAM
    }
}
