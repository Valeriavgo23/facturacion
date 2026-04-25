package com.facturacion.backend.Controll;

import com.facturacion.backend.Model.DTO.PacienteDTO;
import com.facturacion.backend.Service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<PacienteDTO> registrarPaciente(@Valid @RequestBody PacienteDTO pacienteDTO) {
        return new ResponseEntity<>(pacienteService.crearPaciente(pacienteDTO), HttpStatus.CREATED);
    }

    @GetMapping("/buscar/{cedula}")
    public ResponseEntity<PacienteDTO> buscarPaciente(@PathVariable Long cedula) {
        return ResponseEntity.ok(pacienteService.buscarPaciente(cedula));
    }

    @PutMapping
    public ResponseEntity<PacienteDTO> actualizarPaciente(@Valid @RequestBody PacienteDTO pacienteDTO) {
        return ResponseEntity.ok(pacienteService.actualizarPaciente(pacienteDTO));
    }
}