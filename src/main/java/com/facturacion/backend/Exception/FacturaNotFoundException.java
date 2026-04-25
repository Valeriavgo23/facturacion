package com.facturacion.backend.Exception;

public class FacturaNotFoundException extends RuntimeException {
    public FacturaNotFoundException(String message) {
        super(message);
    }

    public FacturaNotFoundException(Integer id) {
        super("No se encontró la factura con el ID: " + id);
    }


}
