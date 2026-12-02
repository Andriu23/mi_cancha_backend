package com.micancha.mapper;

import com.micancha.emuns.EstadoUsuario;
import org.mapstruct.Named;

public class EstadoUsuarioMapper {

    @Named("stringToEstadoUsuario")
    public static EstadoUsuario stringToEstadoUsuario(String estadoUsuario){
        if(estadoUsuario == null) return null;

        return switch (estadoUsuario.toUpperCase()){
            case "ACTIVO" -> EstadoUsuario.ACTIVO;
            case "INACTIVO" -> EstadoUsuario.INACTIVO;
            default -> null;
        };
    }

    @Named("estadoUsuarioToString")
    public static String estadoUsuarioToString(EstadoUsuario estadoUsuario){
        if(estadoUsuario == null) return null;

        return switch (estadoUsuario){
            case ACTIVO -> "ACTIVO";
            case INACTIVO -> "INACTIVO";
            default -> null;
        };
    }
}
