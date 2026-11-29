package com.sispro.sispro.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.usuarios.model.UsuarioRol;

public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, Long> {
}