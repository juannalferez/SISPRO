package com.sispro.sispro.service.inventario;

import java.util.List;
import org.springframework.stereotype.Service;
import com.sispro.sispro.model.inventario.MovimientoInventario;
import com.sispro.sispro.repository.inventario.MovimientoInventarioRepository;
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