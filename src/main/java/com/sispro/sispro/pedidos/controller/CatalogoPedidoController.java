package com.sispro.sispro.pedidos.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sispro.sispro.pedidos.model.EstadoPedido;
import com.sispro.sispro.pedidos.model.Prioridad;
import com.sispro.sispro.pedidos.repository.EstadoPedidoRepository;
import com.sispro.sispro.pedidos.repository.PrioridadRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogoPedidoController {

    private final EstadoPedidoRepository estadoRepository;
    private final PrioridadRepository prioridadRepository;

    @GetMapping("/estados-pedido")
    public List<EstadoPedido> estados() {
        return estadoRepository.findAll();
    }

    @GetMapping("/prioridades")
    public List<Prioridad> prioridades() {
        return prioridadRepository.findAll();
    }
}