package com.sispro.sispro.produccion.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.produccion.dto.EncargadoRequest;
import com.sispro.sispro.produccion.dto.ServicioEtapaRequest;
import com.sispro.sispro.produccion.model.EncargadoEtapa;
import com.sispro.sispro.produccion.model.EtapaProduccion;
import com.sispro.sispro.produccion.model.ServicioEtapa;
import com.sispro.sispro.produccion.repository.EncargadoEtapaRepository;
import com.sispro.sispro.produccion.repository.EtapaProduccionRepository;
import com.sispro.sispro.produccion.repository.ServicioEtapaRepository;
import com.sispro.sispro.servicios.repository.ServicioRepository;
import com.sispro.sispro.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EtapaProduccionService {

    private final EtapaProduccionRepository etapaRepository;
    private final ServicioEtapaRepository servicioEtapaRepository;
    private final EncargadoEtapaRepository encargadoRepository;
    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;

    public EtapaProduccion crear(EtapaProduccion etapa) {
        validar(etapa);
        etapa.setIdEtapa(null);
        if (etapa.getActiva() == null) {
            etapa.setActiva(true);
        }
        return etapaRepository.save(etapa);
    }

    public List<EtapaProduccion> listar() {
        return etapaRepository.findAll();
    }

    public EtapaProduccion actualizar(Long id, EtapaProduccion datos) {
        EtapaProduccion actual = etapaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Etapa no encontrada"));
        validar(datos);
        actual.setNombre(datos.getNombre());
        actual.setDescripcion(datos.getDescripcion());
        actual.setOrdenPredeterminado(datos.getOrdenPredeterminado());
        if (datos.getActiva() != null) {
            actual.setActiva(datos.getActiva());
        }
        return etapaRepository.save(actual);
    }

    public ServicioEtapa agregarEtapaAServicio(Long idServicio, ServicioEtapaRequest req) {
        if (!servicioRepository.existsById(idServicio)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado");
        }
        if (req == null || req.idEtapa() == null || !etapaRepository.existsById(req.idEtapa())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La etapa no existe");
        }
        if (req.orden() == null || req.orden() < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El orden debe ser 1 o mayor");
        }
        if (servicioEtapaRepository.existsByIdServicioAndIdEtapa(idServicio, req.idEtapa())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Esa etapa ya esta en el servicio");
        }
        ServicioEtapa se = new ServicioEtapa();
        se.setIdServicio(idServicio);
        se.setIdEtapa(req.idEtapa());
        se.setOrden(req.orden());
        return servicioEtapaRepository.save(se);
    }

    public List<ServicioEtapa> listarEtapasDeServicio(Long idServicio) {
        return servicioEtapaRepository.findByIdServicioOrderByOrdenAsc(idServicio);
    }

    public EncargadoEtapa agregarEncargado(Long idEtapa, EncargadoRequest req) {
        if (!etapaRepository.existsById(idEtapa)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Etapa no encontrada");
        }
        if (req == null || req.idUsuario() == null || !usuarioRepository.existsById(req.idUsuario())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El usuario no existe");
        }
        if (encargadoRepository.existsByIdUsuarioAndIdEtapa(req.idUsuario(), idEtapa)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese usuario ya es encargado de la etapa");
        }
        EncargadoEtapa e = new EncargadoEtapa();
        e.setIdUsuario(req.idUsuario());
        e.setIdEtapa(idEtapa);
        return encargadoRepository.save(e);
    }

    public List<EncargadoEtapa> listarEncargados(Long idEtapa) {
        return encargadoRepository.findByIdEtapa(idEtapa);
    }

    private void validar(EtapaProduccion e) {
        if (e.getNombre() == null || e.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre de la etapa es obligatorio");
        }
    }
}