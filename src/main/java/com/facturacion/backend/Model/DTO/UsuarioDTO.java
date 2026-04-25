package com.facturacion.backend.Model.DTO;

import com.facturacion.backend.Model.DTO.Entity.RolUsuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UsuarioDTO
(
        Integer idUsuario,
        @NotBlank @Size(min = 3, max = 100) String nombre,
        @NotBlank @Size(min = 4, max = 50) String usuario,
        @NotBlank @Size(min = 8) String contrasena,
        @NotNull RolUsuario rol
) {}
