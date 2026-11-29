package com.sispro.sispro.inventario.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.sispro.sispro.inventario.model.MovimientoInventario;
import com.sispro.sispro.inventario.repository.MovimientoInventarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimientoInventarioService {

    private final MovimientoInventarioRepository movimientoRepository;

    public List<MovimientoInventario> listar(Long idMaterial) {
        if (idMaterial != null) {
            return movimientoRepository.findByIdMaterialOrderByFechaMovimientoDesc(idMaterial);
        }
        return movimientoRepository.findAllByOrderByFechaMovimientoDesc();
    }
}