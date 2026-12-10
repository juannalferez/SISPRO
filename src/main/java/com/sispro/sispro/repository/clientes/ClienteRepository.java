package com.sispro.sispro.repository.clientes;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sispro.sispro.model.clientes.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByDocumento(String documento);

    boolean existsByNit(String nit);

    List<Cliente> findByNombreContainingIgnoreCase(String nombre);
}