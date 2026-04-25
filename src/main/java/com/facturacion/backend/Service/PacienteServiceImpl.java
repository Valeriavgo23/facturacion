package com.facturacion.backend.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.facturacion.backend.Exception.PacienteNotFoundException;
import com.facturacion.backend.Model.DTO.PacienteDTO;

@Service
public class PacienteServiceImpl implements PacienteService {
    private List<PacienteDTO> pacientes;

    public PacienteServiceImpl(){
        this.pacientes = new ArrayList<>();
    }

    @Override
    public PacienteDTO crearPaciente(PacienteDTO pacienteDTO) {
        // Verificar si ya existe un paciente con esa cédula
        for (PacienteDTO p : pacientes) {
            if (p.cedula().equals(pacienteDTO.cedula())) {
                throw new RuntimeException("Ya existe un paciente registrado con la cédula " + pacienteDTO.cedula());
            }
        }

        // Asignar un ID simulado (autoincremental basado en el tamaño de la lista)
        int nuevoId = pacientes.size() + 1;
        var nuevoPaciente = new PacienteDTO(nuevoId, pacienteDTO.cedula(), pacienteDTO.nombre(), 
                                          pacienteDTO.apellido(), pacienteDTO.fechaNacimiento(), 
                                          pacienteDTO.telefono(), pacienteDTO.direccion());
        pacientes.add(nuevoPaciente);
        return nuevoPaciente;
    }

    @Override
    public PacienteDTO actualizarPaciente(PacienteDTO pacienteDTO){
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).cedula().equals(pacienteDTO.cedula())) {
                var pacienteActualizado = new PacienteDTO(
                    pacientes.get(i).idPaciente(), // Conservamos el ID original
                    pacienteDTO.cedula(),
                    pacienteDTO.nombre(),
                    pacienteDTO.apellido(),
                    pacienteDTO.fechaNacimiento(),
                    pacienteDTO.telefono(),
                    pacienteDTO.direccion()
                );
                pacientes.set(i, pacienteActualizado);
                return pacienteActualizado;
            }
        }
        throw new PacienteNotFoundException("No se puede actualizar: paciente no encontrado");
    }

    

    @Override
    public PacienteDTO buscarPaciente(Long cedula) {
        for(PacienteDTO paciente : pacientes){
            if(paciente.cedula().equals(cedula)){
                return paciente;
            }
        }
            throw new PacienteNotFoundException("El paciente no se encontro");
        
    }

    

}
