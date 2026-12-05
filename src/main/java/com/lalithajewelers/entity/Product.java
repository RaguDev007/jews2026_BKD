package com.lalithajewelers.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * ================================================================
 * ENTITY LAYER — Product
 * ----------------------------------------------------------------
 * Core catalogue item (a ring, chain, bangle etc). Belongs to one
 * Category, and can have MANY images (cover photo + gallery) —
 * satisfies the "one or more pictures, optionally" requirement.
 * ================================================================
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    // SEO friendly url slug, e.g. "panchaloham-temple-ring"
    @Column(nullable = false, unique = true, length = 180)
    private String slug;

    // Short paragraph shown on listing cards + used as SEO meta description
    @Column(length = 500)
    private String shortDescription;

    // Full product story / details shown on the product detail page
    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Weight in grams — jewellery buyers always want to see this
    @Column(precision = 6, scale = 3)
    private BigDecimal weightInGrams;

    // e.g. "22K Gold", "92.5 Sterling Silver", "Panchaloham (5-metal alloy)"
    @Column(length = 60)
    private String purity;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Column(nullable = false)
    private Boolean isActive;

    @Column(nullable = false)
    private Boolean isFeatured; // shown on Home page "Featured Collection" rail

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // One product -> many images. cascade=ALL means saving/deleting a
    // product automatically saves/deletes its images too.
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ProductImage> images = new ArrayList<>();

    // ---- lifecycle hooks: auto-fill timestamps & sensible defaults ----
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (isActive == null) isActive = true;
        if (isFeatured == null) isFeatured = false;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
