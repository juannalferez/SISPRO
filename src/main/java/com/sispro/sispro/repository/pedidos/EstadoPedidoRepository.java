package com.sispro.sispro.repository.pedidos;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.pedidos.EstadoPedido;

public interface EstadoPedidoRepository extends JpaRepository<EstadoPedido, Long> {

    Optional<EstadoPedido> findFirstByActivoTrueOrderByOrdenAsc();

    Optional<EstadoPedido> findFirstByNombreIgnoreCase(String nombre);
}