package com.facturacion.backend.Model.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record FacturaDTO(
        Integer idFactura,
        @NotNull @PastOrPresent LocalDate fecha,
        @NotNull @DecimalMin("0.01") @Digits(integer = 10, fraction = 2) Double valor,
        @NotNull Integer cantidad,
        @NotNull Integer idPaciente,
        @NotNull Integer idUsuario) 
{

}
