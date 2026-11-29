package com.sispro.sispro.produccion.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.produccion.model.DetalleEtapa;

public interface DetalleEtapaRepository extends JpaRepository<DetalleEtapa, Long> {

    List<DetalleEtapa> findByIdDetalleOrderByOrdenAscIdDetalleEtapaAsc(Long idDetalle);

    List<DetalleEtapa> findByIdDetalleIn(List<Long> idsDetalle);
}