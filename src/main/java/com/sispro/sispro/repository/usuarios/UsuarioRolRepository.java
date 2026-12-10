package com.sispro.sispro.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.usuarios.UsuarioRol;

public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, Long> {
}