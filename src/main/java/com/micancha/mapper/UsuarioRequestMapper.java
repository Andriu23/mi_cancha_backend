package com.micancha.mapper;

import com.micancha.dto.UsuarioRequestDto;
import com.micancha.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface UsuarioRequestMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "rol", ignore = true)
    @Mapping(target = "contrasena", ignore = true)
    UsuarioEntity toEntity(UsuarioRequestDto dto);
}
