package com.sispro.sispro.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.usuarios.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {
}