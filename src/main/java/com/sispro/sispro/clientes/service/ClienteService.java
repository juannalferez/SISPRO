package com.sispro.sispro.clientes.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.clientes.model.Cliente;
import com.sispro.sispro.clientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente crear(Cliente cliente) {
        validar(cliente);
        if (tieneTexto(cliente.getDocumento()) && clienteRepository.existsByDocumento(cliente.getDocumento())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese documento");
        }
        if (tieneTexto(cliente.getNit()) && clienteRepository.existsByNit(cliente.getNit())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese NIT");
        }
        cliente.setIdCliente(null);
        if (!tieneTexto(cliente.getEstado())) {
            cliente.setEstado("ACTIVO");
        }
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar(String nombre) {
        if (tieneTexto(nombre)) {
            return clienteRepository.findByNombreContainingIgnoreCase(nombre);
        }
        return clienteRepository.findAll();
    }

    public Cliente obtener(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));
    }

    public Cliente actualizar(Long id, Cliente datos) {
        Cliente actual = obtener(id);
        validar(datos);
        if (tieneTexto(datos.getDocumento()) && !datos.getDocumento().equals(actual.getDocumento())
                && clienteRepository.existsByDocumento(datos.getDocumento())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese documento");
        }
        if (tieneTexto(datos.getNit()) && !datos.getNit().equals(actual.getNit())
                && clienteRepository.existsByNit(datos.getNit())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese NIT");
        }
        actual.setNombre(datos.getNombre());
        actual.setTipoCliente(datos.getTipoCliente());
        actual.setDocumento(datos.getDocumento());
        actual.setNit(datos.getNit());
        actual.setTelefono(datos.getTelefono());
        actual.setCorreo(datos.getCorreo());
        actual.setDireccion(datos.getDireccion());
        if (tieneTexto(datos.getEstado())) {
            actual.setEstado(datos.getEstado());
        }
        return clienteRepository.save(actual);
    }

    private void validar(Cliente c) {
        if (!tieneTexto(c.getNombre())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        if (!tieneTexto(c.getTipoCliente())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El tipo de cliente es obligatorio");
        }
        if (!tieneTexto(c.getDocumento()) && !tieneTexto(c.getNit())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe registrar documento o NIT");
        }
    }

    private boolean tieneTexto(String s) {
        return s != null && !s.isBlank();
    }
}