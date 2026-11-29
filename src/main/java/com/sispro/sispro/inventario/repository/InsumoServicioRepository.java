package com.sispro.sispro.inventario.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.inventario.model.InsumoServicio;

public interface InsumoServicioRepository extends JpaRepository<InsumoServicio, Long> {

    List<InsumoServicio> findByIdServicio(Long idServicio);

    boolean existsByIdServicioAndIdMaterial(Long idServicio, Long idMaterial);
}