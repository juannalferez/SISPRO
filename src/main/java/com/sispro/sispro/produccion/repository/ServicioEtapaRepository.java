package com.sispro.sispro.produccion.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.produccion.model.ServicioEtapa;

public interface ServicioEtapaRepository extends JpaRepository<ServicioEtapa, Long> {

    List<ServicioEtapa> findByIdServicioOrderByOrdenAsc(Long idServicio);

    boolean existsByIdServicioAndIdEtapa(Long idServicio, Long idEtapa);
}