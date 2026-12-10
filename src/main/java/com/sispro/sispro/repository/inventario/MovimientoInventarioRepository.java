package com.sispro.sispro.repository.inventario;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.inventario.MovimientoInventario;

public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {

    boolean existsByIdDetalleAndTipo(Long idDetalle, String tipo);

    List<MovimientoInventario> findAllByOrderByFechaMovimientoDesc();

    List<MovimientoInventario> findByIdMaterialOrderByFechaMovimientoDesc(Long idMaterial);
}