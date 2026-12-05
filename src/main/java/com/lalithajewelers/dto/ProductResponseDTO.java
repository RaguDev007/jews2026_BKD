package com.lalithajewelers.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * ================================================================
 * DTO LAYER — ProductResponseDTO
 * ----------------------------------------------------------------
 * What we SEND BACK to the frontend for both the catalogue list
 * and the single product detail page.
 * ================================================================
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String slug;
    private String shortDescription;
    private String description;
    private String categoryName;
    private Long categoryId;
    private String metalType;
    private BigDecimal price;
    private BigDecimal weightInGrams;
    private String purity;
    private Integer stockQuantity;
    private Boolean isFeatured;
    private List<ProductImageDTO> images;
}
