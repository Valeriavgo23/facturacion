package com.facturacion.backend.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.facturacion.backend.Model.DTO.FacturaDTO;
import com.facturacion.backend.Model.DTO.UsuarioDTO;

@Service
public class UsuarioServiceImpl implements UsuarioService{

    private PasswordEncoder passwordEncoder;
    private Map<String, UsuarioDTO> usuarios;
    private Integer usuarioCounter = 1;
    private Integer facturaCounter = 1;
    private List<FacturaDTO> facturasGeneradas;

    public UsuarioServiceImpl(PasswordEncoder passwordEncoder){
        this.passwordEncoder = passwordEncoder;
        this.usuarios = new HashMap<>();
        this.facturasGeneradas = new ArrayList<>();
    }


    @Override
    public FacturaDTO generarFactura(FacturaDTO facturaDTO) {
        Integer id = facturaDTO.idFactura();
        if (id == null) {
            id = facturaCounter++;
        } else if (facturaExiste(id)) {
            throw new RuntimeException("La factura ya existe");
        }

        FacturaDTO facturaGuardada = new FacturaDTO(
            id,
            facturaDTO.fecha(),
            facturaDTO.valor(),
            facturaDTO.cantidad(),
            facturaDTO.idPaciente(),
            facturaDTO.idUsuario()
        );
        facturasGeneradas.add(facturaGuardada);
        return facturaGuardada;
    }

    @Override
    public UsuarioDTO registrarUsuario(UsuarioDTO usuario) {
        // 1. Verificar si el nombre de usuario ya existe
        if (usuarios.containsKey(usuario.usuario())) {
            throw new RuntimeException("El nombre de usuario '" + usuario.usuario() + "' ya está en uso.");
        }

        // 2. Crear una nueva instancia de UsuarioDTO con el ID generado y la contraseña codificada
        UsuarioDTO usuarioGuardado = new UsuarioDTO(
        usuarioCounter++, 
        usuario.nombre(),
        usuario.usuario(),
        passwordEncoder.encode(usuario.contrasena()), // Contraseña codificada
        usuario.rol());
        usuarios.put(usuarioGuardado.usuario(), usuarioGuardado); // Almacena el usuario con el ID y contraseña codificada
        return usuarioGuardado; // Retorna el usuario guardado
    }

    private Boolean facturaExiste(Integer idFactura){
        for (FacturaDTO factura : facturasGeneradas){
            if(factura.idFactura() != null && factura.idFactura().equals(idFactura)){
                return true;
            }
        }
        return false;
        }
    

    

}
