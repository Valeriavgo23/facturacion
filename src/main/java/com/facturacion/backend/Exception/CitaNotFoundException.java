package com.facturacion.backend.Exception;

public class CitaNotFoundException extends RuntimeException {
    public CitaNotFoundException(String message) {
        super(message);
    }

    public CitaNotFoundException(Integer id) {
        super("No se encontró la cita con el ID: " + id);
    }



}
