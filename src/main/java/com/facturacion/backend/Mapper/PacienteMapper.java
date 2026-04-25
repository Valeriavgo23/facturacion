package com.facturacion.backend.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.facturacion.backend.Model.DTO.PacienteDTO;
import com.facturacion.backend.Model.DTO.Entity.Paciente;

@Mapper(componentModel = "spring")
public interface PacienteMapper {

    PacienteMapper INSTANCE = Mappers.getMapper(PacienteMapper.class);

    @Mapping(target = "citas", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    PacienteDTO pacienteToPacienteDTO(Paciente paciente);

    @Mapping(target = "citas", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    Paciente pacienteDTOToPaciente(PacienteDTO pacienteDTO);

}
