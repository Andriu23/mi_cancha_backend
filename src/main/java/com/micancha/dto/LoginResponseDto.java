package com.micancha.dto;

public record LoginResponseDto(
        String token,
        String tipoToken,
        Long id,
        String nombre,
        String email,
        String rol
) {
}
