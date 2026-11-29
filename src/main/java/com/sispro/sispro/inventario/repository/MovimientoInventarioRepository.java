package com.sispro.sispro.inventario.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.inventario.model.MovimientoInventario;

public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {

    boolean existsByIdDetalleAndTipo(Long idDetalle, String tipo);

    List<MovimientoInventario> findAllByOrderByFechaMovimientoDesc();

    List<MovimientoInventario> findByIdMaterialOrderByFechaMovimientoDesc(Long idMaterial);
}