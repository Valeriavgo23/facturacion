package com.facturacion.backend.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.facturacion.backend.Model.DTO.CitaDTO;
import com.facturacion.backend.Model.DTO.FacturaDTO;

@Service
public class FacturaServiceImpl implements FacturaService {

    private Map<FacturaDTO,CitaDTO> facturas;
    private List<CitaDTO> citas;
    private Map<Integer,FacturaDTO> facturasGeneradas;


    public FacturaServiceImpl() {
        this.facturas = new HashMap<>();
        this.citas = new ArrayList<>();
        this.facturas = new HashMap<>();
    }

    @Override
    public Double calcularValor(Double valor, Integer cantidad) {
        return valor * cantidad;
    }

    @Override
    public Map<FacturaDTO, CitaDTO> emitirFactura(FacturaDTO factura, CitaDTO cita) {
        if(FacturaExiste(factura.idFactura())&& citaExiste(cita.idCita())){
            facturas.put(factura, cita);
            return facturas;
        }
        throw new RuntimeException("La factura o la cita no existe");
    }

    @Override
    public FacturaDTO generarFactura(FacturaDTO facturaDTO) {
        if(FacturaExiste(facturaDTO.idFactura())){
            throw new RuntimeException("La factura ya existe");
        }
        facturasGeneradas.put(facturaDTO.idFactura(), facturaDTO);
        return facturaDTO;
        }

    private Boolean FacturaExiste(Integer idFactura){
        for (FacturaDTO factura : facturas.keySet()){
            if(factura.idFactura() != null && factura.idFactura().equals(idFactura)){
                return true;
            }
        }
        return false;
    

    }

    private Boolean citaExiste(Integer idCita){
        for (CitaDTO citas : citas) {
            if(citas.idCita() != null && citas.idCita().equals(idCita)){
                return true;
            }
          
        }
        return false;

    }

    

}
