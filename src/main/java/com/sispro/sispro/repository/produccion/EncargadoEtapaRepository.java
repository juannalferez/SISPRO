package com.sispro.sispro.repository.produccion;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.produccion.EncargadoEtapa;

public interface EncargadoEtapaRepository extends JpaRepository<EncargadoEtapa, Long> {

    List<EncargadoEtapa> findByIdEtapa(Long idEtapa);

    boolean existsByIdUsuarioAndIdEtapa(Long idUsuario, Long idEtapa);
}