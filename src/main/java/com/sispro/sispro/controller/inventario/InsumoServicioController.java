package com.sispro.sispro.controller.inventario;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.sispro.sispro.model.inventario.InsumoServicio;
import com.sispro.sispro.service.inventario.InsumoServicioService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/servicios/{idServicio}/insumos")
@RequiredArgsConstructor
public class InsumoServicioController {

    private final InsumoServicioService insumoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InsumoServicio agregar(@PathVariable Long idServicio, @RequestBody InsumoServicio insumo) {
        return insumoService.agregar(idServicio, insumo);
    }

    @GetMapping
    public List<InsumoServicio> listar(@PathVariable Long idServicio) {
        return insumoService.listar(idServicio);
    }
}