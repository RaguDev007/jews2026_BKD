package com.lalithajewelers.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * ================================================================
 * ENTITY LAYER — ProductImage
 * ----------------------------------------------------------------
 * One row per uploaded photo. A Product can have zero, one, or many.
 * `isCover = true` marks the main thumbnail shown on listing cards;
 * the rest form the gallery on the product detail page.
 * ================================================================
 */
@Entity
@Table(name = "product_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Public URL path, e.g. /uploads/products/abc123.jpg
    @Column(nullable = false, length = 300)
    private String imageUrl;

    // Alt text -> important for SEO & accessibility
    @Column(length = 150)
    private String altText;

    @Column(nullable = false)
    private Boolean isCover;

    @Column(nullable = false)
    private Integer displayOrder;
}
