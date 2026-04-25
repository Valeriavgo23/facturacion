package com.facturacion.backend.Service;

import com.facturacion.backend.Model.DTO.CitaDTO;

public interface CitaService {

    CitaDTO agendarCita(CitaDTO citaDTO);
    String cancelarCita(Integer id);

}
