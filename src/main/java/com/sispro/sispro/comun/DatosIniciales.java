package com.sispro.sispro.comun;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.sispro.sispro.model.pedidos.EstadoPedido;
import com.sispro.sispro.model.pedidos.Prioridad;
import com.sispro.sispro.repository.pedidos.EstadoPedidoRepository;
import com.sispro.sispro.repository.pedidos.PrioridadRepository;
import com.sispro.sispro.model.usuarios.Rol;
import com.sispro.sispro.model.usuarios.Usuario;
import com.sispro.sispro.model.usuarios.UsuarioRol;
import com.sispro.sispro.repository.usuarios.RolRepository;
import com.sispro.sispro.repository.usuarios.UsuarioRepository;
import com.sispro.sispro.repository.usuarios.UsuarioRolRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DatosIniciales implements CommandLineRunner {

    private final EstadoPedidoRepository estadoRepository;
    private final PrioridadRepository prioridadRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioRolRepository usuarioRolRepository;

    @Override
    public void run(String... args) {
        if (estadoRepository.count() == 0) {
            String[] estados = {"Recibido", "En produccion", "Terminado", "Entregado", "Cancelado"};
            for (int i = 0; i < estados.length; i++) {
                EstadoPedido e = new EstadoPedido();
                e.setNombre(estados[i]);
                e.setOrden(i + 1);
                e.setActivo(true);
                estadoRepository.save(e);
            }
        }

        if (prioridadRepository.count() == 0) {
            String[] prioridades = {"Baja", "Normal", "Alta", "Urgente"};
            for (int i = 0; i < prioridades.length; i++) {
                Prioridad p = new Prioridad();
                p.setNombre(prioridades[i]);
                p.setNivel(i + 1);
                p.setActivo(true);
                prioridadRepository.save(p);
            }
        }

        if (usuarioRepository.count() == 0) {
            Rol rol = new Rol();
            rol.setNombre("Administrador");
            rol.setDescripcion("Acceso total al sistema");
            rol = rolRepository.save(rol);

            Usuario u = new Usuario();
            u.setNombre("Administrador");
            u.setCorreo("admin@sispro.local");
            u.setContrasenaHash("PENDIENTE");
            u.setEstadoCuenta("ACTIVO");
            u = usuarioRepository.save(u);

            UsuarioRol ur = new UsuarioRol();
            ur.setIdUsuario(u.getIdUsuario());
            ur.setIdRol(rol.getIdRol());
            usuarioRolRepository.save(ur);
        }
    }
}