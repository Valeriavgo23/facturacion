package com.facturacion.backend.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.facturacion.backend.Exception.CitaNotFoundException;
import com.facturacion.backend.Model.DTO.CitaDTO;

@Service
public class CitaServiceImpl implements CitaService {
    private List<CitaDTO> citas;

    public CitaServiceImpl(){
        this.citas = new ArrayList<>();
    }


    @Override
    public CitaDTO agendarCita(CitaDTO citaDTO) {
        if (citaExiste(citaDTO.idCita())) {
            throw new RuntimeException("La cita ya existe");
        }
        citas.add(citaDTO);
        return citaDTO;
    }

    @Override
    public String cancelarCita(Integer id) {
        boolean eliminado = citas.removeIf(cita -> cita.idCita() != null && cita.idCita().equals(id));
        
        if (!eliminado) {
            throw new CitaNotFoundException(id);
        }
        return "Cita cancelada exitosamente";
    }

    private Boolean citaExiste(Integer id){
        for (CitaDTO cita : citas){
            if (cita.idCita() != null && cita.idCita().equals(id)) {
                return true;
            }
        }
        return false;
    }
    


}
