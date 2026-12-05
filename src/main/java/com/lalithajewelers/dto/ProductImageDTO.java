package com.lalithajewelers.dto;

import lombok.*;

/** DTO LAYER — ProductImageDTO: one image belonging to a product. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImageDTO {
    private Long id;
    private String imageUrl;
    private String altText;
    private Boolean isCover;
    private Integer displayOrder;
}
