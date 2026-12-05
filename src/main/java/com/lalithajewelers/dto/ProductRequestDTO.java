package com.lalithajewelers.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

/**
 * ================================================================
 * DTO LAYER — ProductRequestDTO
 * ----------------------------------------------------------------
 * What the ADMIN PANEL sends when creating/editing a product.
 * Images are uploaded separately as multipart files (see
 * AdminProductController) — this DTO only carries the text fields.
 * ================================================================
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequestDTO {

    @NotBlank(message = "Product name is required")
    @Size(max = 150)
    private String name;

    @Size(max = 500, message = "Short description should be under 500 characters")
    private String shortDescription;

    private String description;

    @NotNull(message = "Please select a category")
    private Long categoryId;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    @DecimalMin(value = "0.0", inclusive = false, message = "Weight must be greater than 0")
    private BigDecimal weightInGrams;

    private String purity;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stockQuantity;

    private Boolean isActive;

    private Boolean isFeatured;
}
