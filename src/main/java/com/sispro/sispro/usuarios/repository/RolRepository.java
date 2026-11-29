package com.sispro.sispro.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.usuarios.model.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {
}