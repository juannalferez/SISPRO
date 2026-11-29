package com.sispro.sispro.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.inventario.model.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {
}