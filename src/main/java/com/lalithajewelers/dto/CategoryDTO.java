package com.lalithajewelers.dto;

import com.lalithajewelers.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * ================================================================
 * DTO LAYER — CategoryDTO
 * ----------------------------------------------------------------
 * DTOs (Data Transfer Objects) are what actually travels between
 * the frontend (React) and backend over JSON. We NEVER expose
 * @Entity classes directly on the API — this keeps the database
 * structure decoupled from the API "contract" and lets us validate
 * incoming data cleanly.
 * ================================================================
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDTO {

    private Long id;

    @NotBlank(message = "Category name is required")
    private String name;

    private String slug;

    @NotNull(message = "Metal type is required (GOLD, SILVER or PANCHALOHAM)")
    private Category.MetalType metalType;

    private String description;
}
