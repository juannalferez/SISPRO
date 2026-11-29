package com.sispro.sispro.servicios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.servicios.model.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}