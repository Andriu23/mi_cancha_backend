package com.micancha.mapper;

import com.micancha.dto.UsuarioDto;
import com.micancha.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(source = "rol.id", target = "rolId")
    UsuarioDto toDto(UsuarioEntity usuarioEntity);
    List<UsuarioDto> toDto(List<UsuarioEntity> usuarioEntitys);

    @Mapping(target = "rol.id", source = "rolId")
    @Mapping(target = "contrasena", ignore = true)
    UsuarioEntity toEntity(UsuarioDto usuarioDto);
}
