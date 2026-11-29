package com.sispro.sispro.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.pedidos.model.Prioridad;

public interface PrioridadRepository extends JpaRepository<Prioridad, Long> {
}