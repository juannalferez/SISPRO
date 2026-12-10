package com.sispro.sispro.repository.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.usuarios.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}