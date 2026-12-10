package com.sispro.sispro.controller.inventario;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.sispro.sispro.model.inventario.MovimientoInventario;
import com.sispro.sispro.service.inventario.MovimientoInventarioService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/movimientos-inventario")
@RequiredArgsConstructor
public class MovimientoInventarioController {

    private final MovimientoInventarioService movimientoService;

    @GetMapping
    public List<MovimientoInventario> listar(@RequestParam(required = false) Long idMaterial) {
        return movimientoService.listar(idMaterial);
    }
}