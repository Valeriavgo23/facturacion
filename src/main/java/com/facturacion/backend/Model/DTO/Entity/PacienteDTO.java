package com.facturacion.backend.Model.DTO.Entity;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PacienteDTO(
        Integer idPaciente,
        @NotNull @Min(1000000) @Max(9999999999L) Long cedula,
        @NotBlank @Size(min = 3, max = 100) String nombre,
        @NotBlank @Size(min = 3, max = 100) String apellido,
        @NotNull @PastOrPresent LocalDate fechaNacimiento,
        @NotBlank @Pattern(regexp = "^[0-9]{10}$") String telefono,
        @NotBlank @Size(min = 5, max = 200) String direccion) {
}
