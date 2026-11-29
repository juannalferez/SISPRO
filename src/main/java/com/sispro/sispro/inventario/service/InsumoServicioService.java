package com.sispro.sispro.inventario.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.inventario.model.InsumoServicio;
import com.sispro.sispro.inventario.repository.InsumoServicioRepository;
import com.sispro.sispro.inventario.repository.MaterialRepository;
import com.sispro.sispro.servicios.repository.ServicioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsumoServicioService {

    private final InsumoServicioRepository insumoRepository;
    private final ServicioRepository servicioRepository;
    private final MaterialRepository materialRepository;

    public InsumoServicio agregar(Long idServicio, InsumoServicio insumo) {
        if (!servicioRepository.existsById(idServicio)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado");
        }
        if (insumo.getIdMaterial() == null || !materialRepository.existsById(insumo.getIdMaterial())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El material no existe");
        }
        if (insumo.getCantidadRequerida() == null || insumo.getCantidadRequerida().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad requerida debe ser mayor a 0");
        }
        if (insumoRepository.existsByIdServicioAndIdMaterial(idServicio, insumo.getIdMaterial())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese material ya esta en el servicio");
        }
        insumo.setIdInsumoServicio(null);
        insumo.setIdServicio(idServicio);
        return insumoRepository.save(insumo);
    }

    public List<InsumoServicio> listar(Long idServicio) {
        return insumoRepository.findByIdServicio(idServicio);
    }
}