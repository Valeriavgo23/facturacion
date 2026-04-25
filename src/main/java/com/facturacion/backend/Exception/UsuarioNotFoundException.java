package com.facturacion.backend.Exception;

public class UsuarioNotFoundException extends RuntimeException {
    public UsuarioNotFoundException(String message) {
        super(message);
    }

    public UsuarioNotFoundException(Integer id) {
        super("No se encontró el usuario con el ID: " + id);
    }


}
