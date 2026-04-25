package com.facturacion.backend.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.facturacion.backend.Model.DTO.FacturaDTO;
import com.facturacion.backend.Model.DTO.Entity.Factura;

@Mapper(componentModel = "spring")
public interface FacturaMapper {

    FacturaMapper INSTANCE = Mappers.getMapper(FacturaMapper.class);

    @Mapping(source = "paciente.idPaciente", target = "idPaciente")
    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    FacturaDTO facturaToFacturaDTO(Factura factura);

    @Mapping(source = "idPaciente", target = "paciente.idPaciente")
    @Mapping(source = "idUsuario", target = "usuario.idUsuario")
    Factura facturaDTOToFactura(FacturaDTO facturaDTO);


}
