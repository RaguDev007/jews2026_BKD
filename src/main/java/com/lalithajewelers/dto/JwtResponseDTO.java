package com.lalithajewelers.dto;

import lombok.*;

/** DTO LAYER — JwtResponseDTO: returned to admin panel after a successful login. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtResponseDTO {
    private String token;
    private String username;
    private String fullName;
}
