package com.facturacion.backend.Model.DTO;

import java.time.LocalDateTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CitaDTO( 
        Integer idCita,
        @NotNull @FutureOrPresent LocalDateTime fecha,
        @NotBlank @Size(min = 10, max = 500) String motivo,
        @NotNull Integer idPaciente
)
{}

