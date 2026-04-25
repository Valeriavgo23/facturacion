package com.facturacion.backend.Service;

import com.facturacion.backend.Model.DTO.PacienteDTO;

public interface PacienteService {
    PacienteDTO buscarPaciente(Long cedula);
    PacienteDTO crearPaciente(PacienteDTO pacienteDTO);
    PacienteDTO actualizarPaciente(PacienteDTO pacienteDTO);
}
