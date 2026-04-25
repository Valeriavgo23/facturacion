package com.facturacion.backend.Controll;

import com.facturacion.backend.Model.DTO.CitaDTO;
import com.facturacion.backend.Model.DTO.FacturaDTO;
import com.facturacion.backend.Service.FacturaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @PostMapping
    public ResponseEntity<FacturaDTO> generarFactura(@Valid @RequestBody FacturaDTO facturaDTO) {
        FacturaDTO nuevaFactura = facturaService.generarFactura(facturaDTO);
        return new ResponseEntity<>(nuevaFactura, HttpStatus.CREATED);
    }

    @GetMapping("/calcular")
    public ResponseEntity<Double> calcularValor(@RequestParam Double valor, @RequestParam Integer cantidad) {
        return ResponseEntity.ok(facturaService.calcularValor(valor, cantidad));
    }

    @PostMapping("/emitir")
    public ResponseEntity<Map<FacturaDTO, CitaDTO>> emitirFactura(@RequestBody EmitirRequest request) {
        return ResponseEntity.ok(facturaService.emitirFactura(request.factura(), request.cita()));
    }

    // DTO interno para la petición de emisión
    public record EmitirRequest(FacturaDTO factura, CitaDTO cita) {}
}
