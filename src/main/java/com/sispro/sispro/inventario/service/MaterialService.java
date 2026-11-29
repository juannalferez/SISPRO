package com.sispro.sispro.inventario.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.inventario.model.Material;
import com.sispro.sispro.inventario.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;

    public Material crear(Material material) {
        validar(material);
        material.setIdMaterial(null);
        if (material.getStockMinimo() == null) {
            material.setStockMinimo(BigDecimal.ZERO);
        }
        if (material.getExistenciaActual() == null) {
            material.setExistenciaActual(BigDecimal.ZERO);
        }
        material.setFechaActualizacion(LocalDateTime.now());
        return materialRepository.save(material);
    }

    public List<Material> listar() {
        return materialRepository.findAll();
    }

    public Material obtener(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Material no encontrado"));
    }

    public Material actualizar(Long id, Material datos) {
        Material actual = obtener(id);
        validar(datos);
        actual.setNombre(datos.getNombre());
        actual.setUnidadMedida(datos.getUnidadMedida());
        if (datos.getStockMinimo() != null) {
            actual.setStockMinimo(datos.getStockMinimo());
        }
        actual.setFechaActualizacion(LocalDateTime.now());
        return materialRepository.save(actual);
    }

    private void validar(Material m) {
        if (m.getNombre() == null || m.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre del material es obligatorio");
        }
        if (m.getUnidadMedida() == null || m.getUnidadMedida().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La unidad de medida es obligatoria");
        }
    }
}