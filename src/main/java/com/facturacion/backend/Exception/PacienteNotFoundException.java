package com.facturacion.backend.Exception;

public class PacienteNotFoundException extends RuntimeException {
    public PacienteNotFoundException(String message) {
        super(message);
    }

    public PacienteNotFoundException(Integer id) {
        super("No se encontró el paciente con el ID: " + id);
    }


}
