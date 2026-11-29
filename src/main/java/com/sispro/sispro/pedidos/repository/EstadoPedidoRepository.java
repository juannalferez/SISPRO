package com.sispro.sispro.pedidos.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.pedidos.model.EstadoPedido;

public interface EstadoPedidoRepository extends JpaRepository<EstadoPedido, Long> {

    Optional<EstadoPedido> findFirstByActivoTrueOrderByOrdenAsc();

    Optional<EstadoPedido> findFirstByNombreIgnoreCase(String nombre);
}