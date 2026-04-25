package com.facturacion.backend.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.facturacion.backend.Model.DTO.CitaDTO;
import com.facturacion.backend.Model.DTO.Entity.Cita;

@Mapper(componentModel = "spring")
public interface CitaMapper {

    CitaMapper INSTANCE = Mappers.getMapper(CitaMapper.class);

    @Mapping(source = "paciente.idPaciente", target = "idPaciente")
    CitaDTO citaToCitaDTO(Cita cita);

    @Mapping(source = "idPaciente", target = "paciente.idPaciente")
    Cita citaDTOToCita(CitaDTO citaDTO);

}
