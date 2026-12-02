package com.micancha.exception;

public class UsuarioNoEncontradoException extends RuntimeException {
    public UsuarioNoEncontradoException(String mensage) {
        super(mensage);
    }
}
