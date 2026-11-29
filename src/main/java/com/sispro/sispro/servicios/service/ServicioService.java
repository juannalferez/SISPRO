package com.sispro.sispro.servicios.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.servicios.model.Servicio;
import com.sispro.sispro.servicios.repository.ServicioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository servicioRepository;

    public Servicio crear(Servicio servicio) {
        validar(servicio);
        servicio.setIdServicio(null);
        if (servicio.getActivo() == null) {
            servicio.setActivo(true);
        }
        return servicioRepository.save(servicio);
    }

    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    public Servicio obtener(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado"));
    }

    public Servicio actualizar(Long id, Servicio datos) {
        Servicio actual = obtener(id);
        validar(datos);
        actual.setNombre(datos.getNombre());
        actual.setDescripcion(datos.getDescripcion());
        if (datos.getActivo() != null) {
            actual.setActivo(datos.getActivo());
        }
        return servicioRepository.save(actual);
    }

    private void validar(Servicio s) {
        if (s.getNombre() == null || s.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre del servicio es obligatorio");
        }
    }
}