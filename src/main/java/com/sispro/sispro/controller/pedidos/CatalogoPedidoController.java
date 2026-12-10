package com.sispro.sispro.controller.pedidos;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sispro.sispro.model.pedidos.EstadoPedido;
import com.sispro.sispro.model.pedidos.Prioridad;
import com.sispro.sispro.repository.pedidos.EstadoPedidoRepository;
import com.sispro.sispro.repository.pedidos.PrioridadRepository;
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