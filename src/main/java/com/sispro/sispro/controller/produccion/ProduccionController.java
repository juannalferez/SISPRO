package com.sispro.sispro.controller.produccion;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.sispro.sispro.dto.produccion.AvanceEtapaRequest;
import com.sispro.sispro.dto.produccion.EtapaPedidoResponse;
import com.sispro.sispro.service.produccion.ProduccionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProduccionController {

    private final ProduccionService produccionService;

    @GetMapping("/pedidos/{idPedido}/etapas")
    public List<EtapaPedidoResponse> etapasDelPedido(@PathVariable Long idPedido) {
        return produccionService.listarPorPedido(idPedido);
    }

    @PatchMapping("/detalle-etapas/{id}")
    public EtapaPedidoResponse avanzar(@PathVariable Long id, @RequestBody AvanceEtapaRequest request) {
        return produccionService.avanzar(id, request);
    }
}