package com.facturacion.backend.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.facturacion.backend.Model.DTO.UsuarioDTO;
import com.facturacion.backend.Model.DTO.Entity.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

UsuarioMapper INSTANCE = Mappers.getMapper(UsuarioMapper.class);

    @Mapping(target = "facturas", ignore = true)
    UsuarioDTO usuarioToUsuarioDTO(Usuario usuario);

    @Mapping(target = "facturas", ignore = true)
    Usuario usuarioDTOToUsuario(UsuarioDTO usuarioDTO);
}

