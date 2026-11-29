package com.sispro.sispro.produccion.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.produccion.model.EncargadoEtapa;

public interface EncargadoEtapaRepository extends JpaRepository<EncargadoEtapa, Long> {

    List<EncargadoEtapa> findByIdEtapa(Long idEtapa);

    boolean existsByIdUsuarioAndIdEtapa(Long idUsuario, Long idEtapa);
}