package com.sispro.sispro.repository.inventario;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.inventario.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {
}