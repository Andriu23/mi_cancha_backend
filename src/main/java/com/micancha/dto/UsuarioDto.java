package com.micancha.dto;

public record UsuarioDto(
        Long id,
        String nombre,
        String telefono,
        String email,
        String estado,
        Long rolId
) {

}
