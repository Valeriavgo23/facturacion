package com.facturacion.backend.Service;

import java.util.Map;

import com.facturacion.backend.Model.DTO.CitaDTO;
import com.facturacion.backend.Model.DTO.FacturaDTO;

public interface FacturaService {
    FacturaDTO generarFactura(FacturaDTO facturaDTO);
    Double calcularValor(Double valor, Integer cantidad );
    Map<FacturaDTO,CitaDTO> emitirFactura(FacturaDTO factura,CitaDTO cita);


}
