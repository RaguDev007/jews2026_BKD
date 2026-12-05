package com.lalithajewelers.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/** DTO LAYER — AdminLoginRequestDTO: admin panel login payload. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminLoginRequestDTO {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
