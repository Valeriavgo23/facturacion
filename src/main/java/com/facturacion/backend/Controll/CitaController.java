package com.facturacion.backend.Controll;

import com.facturacion.backend.Model.DTO.CitaDTO;
import com.facturacion.backend.Service.CitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @PostMapping
    public ResponseEntity<CitaDTO> agendarCita(@Valid @RequestBody CitaDTO citaDTO) {
        CitaDTO nuevaCita = citaService.agendarCita(citaDTO);
        return new ResponseEntity<>(nuevaCita, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelarCita(@PathVariable Integer id) {
        String mensaje = citaService.cancelarCita(id);
        return ResponseEntity.ok(mensaje);
    }
}
