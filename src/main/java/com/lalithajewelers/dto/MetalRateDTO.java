package com.lalithajewelers.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO LAYER — MetalRateDTO: used both to display rates and for admin to update them. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetalRateDTO {
    private String metalType; // GOLD_22K, GOLD_24K, SILVER

    @NotNull(message = "Rate is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Rate must be greater than 0")
    private BigDecimal ratePerGram;

    private String market;
    private LocalDateTime updatedAt;
}
