package com.sispro.sispro.controller.produccion;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.sispro.sispro.dto.produccion.EncargadoRequest;
import com.sispro.sispro.dto.produccion.ServicioEtapaRequest;
import com.sispro.sispro.model.produccion.EncargadoEtapa;
import com.sispro.sispro.model.produccion.EtapaProduccion;
import com.sispro.sispro.model.produccion.ServicioEtapa;
import com.sispro.sispro.service.produccion.EtapaProduccionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EtapaProduccionController {

    private final EtapaProduccionService etapaService;

    @PostMapping("/etapas")
    @ResponseStatus(HttpStatus.CREATED)
    public EtapaProduccion crear(@RequestBody EtapaProduccion etapa) {
        return etapaService.crear(etapa);
    }

    @GetMapping("/etapas")
    public List<EtapaProduccion> listar() {
        return etapaService.listar();
    }

    @PutMapping("/etapas/{id}")
    public EtapaProduccion actualizar(@PathVariable Long id, @RequestBody EtapaProduccion etapa) {
        return etapaService.actualizar(id, etapa);
    }

    @PostMapping("/servicios/{idServicio}/etapas")
    @ResponseStatus(HttpStatus.CREATED)
    public ServicioEtapa agregarEtapaAServicio(@PathVariable Long idServicio, @RequestBody ServicioEtapaRequest request) {
        return etapaService.agregarEtapaAServicio(idServicio, request);
    }

    @GetMapping("/servicios/{idServicio}/etapas")
    public List<ServicioEtapa> listarEtapasDeServicio(@PathVariable Long idServicio) {
        return etapaService.listarEtapasDeServicio(idServicio);
    }

    @PostMapping("/etapas/{idEtapa}/encargados")
    @ResponseStatus(HttpStatus.CREATED)
    public EncargadoEtapa agregarEncargado(@PathVariable Long idEtapa, @RequestBody EncargadoRequest request) {
        return etapaService.agregarEncargado(idEtapa, request);
    }

    @GetMapping("/etapas/{idEtapa}/encargados")
    public List<EncargadoEtapa> listarEncargados(@PathVariable Long idEtapa) {
        return etapaService.listarEncargados(idEtapa);
    }
}