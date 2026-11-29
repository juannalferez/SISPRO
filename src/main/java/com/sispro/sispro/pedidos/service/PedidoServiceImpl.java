package com.sispro.sispro.pedidos.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.clientes.model.Cliente;
import com.sispro.sispro.clientes.repository.ClienteRepository;
import com.sispro.sispro.inventario.model.InsumoServicio;
import com.sispro.sispro.inventario.model.Material;
import com.sispro.sispro.inventario.model.MovimientoInventario;
import com.sispro.sispro.inventario.repository.InsumoServicioRepository;
import com.sispro.sispro.inventario.repository.MaterialRepository;
import com.sispro.sispro.inventario.repository.MovimientoInventarioRepository;
import com.sispro.sispro.pedidos.dto.DetalleRequest;
import com.sispro.sispro.pedidos.dto.MaterialNecesario;
import com.sispro.sispro.pedidos.dto.PedidoRequest;
import com.sispro.sispro.pedidos.dto.PedidoResponse;
import com.sispro.sispro.pedidos.dto.VerificacionMateriales;
import com.sispro.sispro.pedidos.model.DetallePedido;
import com.sispro.sispro.pedidos.model.EstadoPedido;
import com.sispro.sispro.pedidos.model.Pedido;
import com.sispro.sispro.pedidos.model.Prioridad;
import com.sispro.sispro.pedidos.repository.DetallePedidoRepository;
import com.sispro.sispro.pedidos.repository.EstadoPedidoRepository;
import com.sispro.sispro.pedidos.repository.PedidoRepository;
import com.sispro.sispro.pedidos.repository.PrioridadRepository;
import com.sispro.sispro.produccion.model.DetalleEtapa;
import com.sispro.sispro.produccion.model.ServicioEtapa;
import com.sispro.sispro.produccion.repository.DetalleEtapaRepository;
import com.sispro.sispro.produccion.repository.ServicioEtapaRepository;
import com.sispro.sispro.servicios.model.Servicio;
import com.sispro.sispro.servicios.repository.ServicioRepository;
import com.sispro.sispro.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements IPedidoService {

    private static final String ESTADO_EN_PRODUCCION = "En produccion";
    private static final List<String> ESTADOS_CERRADOS = List.of("cancelado", "terminado", "entregado");

    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detalleRepository;
    private final EstadoPedidoRepository estadoRepository;
    private final PrioridadRepository prioridadRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final ServicioRepository servicioRepository;
    private final InsumoServicioRepository insumoRepository;
    private final MaterialRepository materialRepository;
    private final MovimientoInventarioRepository movimientoRepository;
    private final ServicioEtapaRepository servicioEtapaRepository;
    private final DetalleEtapaRepository detalleEtapaRepository;

    @Override
    @Transactional
    public PedidoResponse crearPedido(PedidoRequest req) {
        if (req == null || req.detalles() == null || req.detalles().isEmpty()) {
            throw error(HttpStatus.BAD_REQUEST, "El pedido debe tener al menos un servicio");
        }
        if (req.idCliente() == null || !clienteRepository.existsById(req.idCliente())) {
            throw error(HttpStatus.BAD_REQUEST, "El cliente no existe");
        }
        if (req.idUsuario() == null || !usuarioRepository.existsById(req.idUsuario())) {
            throw error(HttpStatus.BAD_REQUEST, "El usuario que registra el pedido no existe");
        }
        if (req.idPrioridad() == null || !prioridadRepository.existsById(req.idPrioridad())) {
            throw error(HttpStatus.BAD_REQUEST, "La prioridad no existe");
        }
        if (req.fechaEntrega() != null && req.fechaEntrega().isBefore(LocalDate.now())) {
            throw error(HttpStatus.BAD_REQUEST, "La fecha de entrega no puede ser anterior a hoy");
        }

        for (DetalleRequest d : req.detalles()) {
            if (d.idServicio() == null) {
                throw error(HttpStatus.BAD_REQUEST, "Cada detalle debe indicar un servicio");
            }
            Servicio s = servicioRepository.findById(d.idServicio())
                    .orElseThrow(() -> error(HttpStatus.BAD_REQUEST, "El servicio " + d.idServicio() + " no existe"));
            if (!Boolean.TRUE.equals(s.getActivo())) {
                throw error(HttpStatus.BAD_REQUEST, "El servicio " + s.getNombre() + " esta inactivo");
            }
            if (d.cantidad() == null || d.cantidad() <= 0) {
                throw error(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor a 0");
            }
        }

        EstadoPedido estadoInicial = estadoRepository.findFirstByActivoTrueOrderByOrdenAsc()
                .orElseThrow(() -> error(HttpStatus.INTERNAL_SERVER_ERROR, "No hay estados de pedido configurados"));

        Pedido p = new Pedido();
        p.setIdCliente(req.idCliente());
        p.setIdUsuario(req.idUsuario());
        p.setIdEstado(estadoInicial.getIdEstado());
        p.setIdPrioridad(req.idPrioridad());
        p.setFechaEntrega(req.fechaEntrega());
        p.setObservaciones(req.observaciones());
        p = pedidoRepository.save(p);

        for (DetalleRequest d : req.detalles()) {
            DetallePedido dp = new DetallePedido();
            dp.setIdPedido(p.getIdPedido());
            dp.setIdServicio(d.idServicio());
            dp.setCantidad(d.cantidad());
            dp.setEspecificaciones(d.especificaciones());
            detalleRepository.save(dp);
        }
        return armar(p);
    }

    @Override
    public PedidoResponse consultarPedido(Long idPedido) {
        return armar(buscar(idPedido));
    }

    @Override
    public List<PedidoResponse> listarPedidos(Long idEstado) {
        List<Pedido> pedidos = (idEstado != null)
                ? pedidoRepository.findByIdEstado(idEstado)
                : pedidoRepository.findAll();
        return pedidos.stream().map(this::armar).toList();
    }

    @Override
    @Transactional
    public PedidoResponse cambiarEstado(Long idPedido, Long idEstado) {
        Pedido p = buscar(idPedido);
        if (idEstado == null) {
            throw error(HttpStatus.BAD_REQUEST, "Debe indicar el nuevo estado");
        }
        EstadoPedido nuevo = estadoRepository.findById(idEstado)
                .orElseThrow(() -> error(HttpStatus.BAD_REQUEST, "El estado no existe"));
        if (!Boolean.TRUE.equals(nuevo.getActivo())) {
            throw error(HttpStatus.BAD_REQUEST, "El estado esta inactivo");
        }
        if (ESTADO_EN_PRODUCCION.equalsIgnoreCase(nuevo.getNombre())) {
            throw error(HttpStatus.BAD_REQUEST,
                    "Para pasar a En produccion use la opcion iniciar-produccion (descuenta los materiales)");
        }
        p.setIdEstado(nuevo.getIdEstado());
        return armar(pedidoRepository.save(p));
    }

    @Override
    public VerificacionMateriales verificarMateriales(Long idPedido) {
        Pedido p = buscar(idPedido);

        Map<Long, BigDecimal> necesarios = new LinkedHashMap<>();
        for (DetallePedido d : detalleRepository.findByIdPedido(p.getIdPedido())) {
            BigDecimal cantidad = BigDecimal.valueOf(d.getCantidad());
            for (InsumoServicio i : insumoRepository.findByIdServicio(d.getIdServicio())) {
                necesarios.merge(i.getIdMaterial(), i.getCantidadRequerida().multiply(cantidad), BigDecimal::add);
            }
        }

        List<MaterialNecesario> lista = new ArrayList<>();
        boolean todoSuficiente = true;
        for (Map.Entry<Long, BigDecimal> e : necesarios.entrySet()) {
            Material m = materialRepository.findById(e.getKey())
                    .orElseThrow(() -> error(HttpStatus.INTERNAL_SERVER_ERROR, "Material no encontrado"));
            BigDecimal disponible = m.getExistenciaActual();
            boolean suficiente = disponible.compareTo(e.getValue()) >= 0;
            BigDecimal faltante = suficiente ? BigDecimal.ZERO : e.getValue().subtract(disponible);
            if (!suficiente) {
                todoSuficiente = false;
            }
            lista.add(new MaterialNecesario(m.getIdMaterial(), m.getNombre(), m.getUnidadMedida(),
                    e.getValue(), disponible, suficiente, faltante));
        }
        return new VerificacionMateriales(p.getIdPedido(), todoSuficiente, lista);
    }

    @Override
    @Transactional
    public PedidoResponse iniciarProduccion(Long idPedido, Long idUsuario) {
        Pedido p = buscar(idPedido);
        if (idUsuario == null || !usuarioRepository.existsById(idUsuario)) {
            throw error(HttpStatus.BAD_REQUEST, "El usuario responsable no existe");
        }

        String estadoActual = estadoRepository.findById(p.getIdEstado()).map(EstadoPedido::getNombre).orElse("");
        if (ESTADOS_CERRADOS.contains(estadoActual.toLowerCase())) {
            throw error(HttpStatus.CONFLICT, "No se puede iniciar la produccion de un pedido en estado " + estadoActual);
        }

        List<DetallePedido> detalles = detalleRepository.findByIdPedido(p.getIdPedido());
        for (DetallePedido d : detalles) {
            if (movimientoRepository.existsByIdDetalleAndTipo(d.getIdDetalle(), "SALIDA")) {
                throw error(HttpStatus.CONFLICT, "La produccion de este pedido ya fue iniciada");
            }
        }

        for (DetallePedido d : detalles) {
            if (servicioEtapaRepository.findByIdServicioOrderByOrdenAsc(d.getIdServicio()).isEmpty()) {
                String nombre = servicioRepository.findById(d.getIdServicio()).map(Servicio::getNombre).orElse("");
                throw error(HttpStatus.CONFLICT,
                        "El servicio " + nombre + " no tiene etapas de produccion configuradas");
            }
        }

        VerificacionMateriales verificacion = verificarMateriales(idPedido);
        if (!verificacion.materialesSuficientes()) {
            String faltantes = verificacion.materiales().stream()
                    .filter(m -> !m.suficiente())
                    .map(m -> m.material() + " (faltan " + m.faltante().stripTrailingZeros().toPlainString()
                            + " " + m.unidadMedida() + ")")
                    .collect(Collectors.joining(", "));
            throw error(HttpStatus.CONFLICT, "Faltan materiales: " + faltantes);
        }

        EstadoPedido enProduccion = estadoRepository.findFirstByNombreIgnoreCase(ESTADO_EN_PRODUCCION)
                .orElseThrow(() -> error(HttpStatus.INTERNAL_SERVER_ERROR,
                        "No existe el estado " + ESTADO_EN_PRODUCCION));

        for (DetallePedido d : detalles) {
            BigDecimal unidades = BigDecimal.valueOf(d.getCantidad());
            for (InsumoServicio i : insumoRepository.findByIdServicio(d.getIdServicio())) {
                BigDecimal cantidad = i.getCantidadRequerida().multiply(unidades);

                Material m = materialRepository.findById(i.getIdMaterial())
                        .orElseThrow(() -> error(HttpStatus.INTERNAL_SERVER_ERROR, "Material no encontrado"));
                m.setExistenciaActual(m.getExistenciaActual().subtract(cantidad));
                m.setFechaActualizacion(LocalDateTime.now());
                materialRepository.save(m);

                MovimientoInventario mov = new MovimientoInventario();
                mov.setIdMaterial(m.getIdMaterial());
                mov.setIdUsuario(idUsuario);
                mov.setIdDetalle(d.getIdDetalle());
                mov.setTipo("SALIDA");
                mov.setCantidad(cantidad);
                mov.setMotivo("Inicio de produccion del pedido " + idPedido);
                movimientoRepository.save(mov);
            }

            for (ServicioEtapa se : servicioEtapaRepository.findByIdServicioOrderByOrdenAsc(d.getIdServicio())) {
                DetalleEtapa de = new DetalleEtapa();
                de.setIdDetalle(d.getIdDetalle());
                de.setIdEtapa(se.getIdEtapa());
                de.setOrden(se.getOrden());
                de.setEstado("PENDIENTE");
                detalleEtapaRepository.save(de);
            }
        }

        p.setIdEstado(enProduccion.getIdEstado());
        return armar(pedidoRepository.save(p));
    }

    private Pedido buscar(Long idPedido) {
        return pedidoRepository.findById(idPedido)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Pedido no encontrado"));
    }

    private PedidoResponse armar(Pedido p) {
        String cliente = clienteRepository.findById(p.getIdCliente()).map(Cliente::getNombre).orElse("");
        String estado = estadoRepository.findById(p.getIdEstado()).map(EstadoPedido::getNombre).orElse("");
        String prioridad = prioridadRepository.findById(p.getIdPrioridad()).map(Prioridad::getNombre).orElse("");
        List<DetallePedido> detalles = detalleRepository.findByIdPedido(p.getIdPedido());
        return new PedidoResponse(p.getIdPedido(), p.getIdCliente(), cliente, estado, prioridad,
                p.getFechaSolicitud(), p.getFechaEntrega(), p.getObservaciones(), detalles);
    }

    private ResponseStatusException error(HttpStatus status, String mensaje) {
        return new ResponseStatusException(status, mensaje);
    }
}