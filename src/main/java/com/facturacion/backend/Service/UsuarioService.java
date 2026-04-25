package com.facturacion.backend.Service;

import com.facturacion.backend.Model.DTO.FacturaDTO;

import com.facturacion.backend.Model.DTO.UsuarioDTO;

public interface UsuarioService {
    FacturaDTO generarFactura(FacturaDTO facturaDTO);
    UsuarioDTO registrarUsuario(UsuarioDTO usuario);

}
