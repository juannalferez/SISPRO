package com.sispro.sispro.repository.pedidos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.pedidos.Prioridad;

public interface PrioridadRepository extends JpaRepository<Prioridad, Long> {
}