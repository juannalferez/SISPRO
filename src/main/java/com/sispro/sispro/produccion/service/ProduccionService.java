package com.sispro.sispro.produccion.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.sispro.sispro.pedidos.model.DetallePedido;
import com.sispro.sispro.pedidos.model.EstadoPedido;
import com.sispro.sispro.pedidos.model.Pedido;
import com.sispro.sispro.pedidos.repository.DetallePedidoRepository;
import com.sispro.sispro.pedidos.repository.EstadoPedidoRepository;
import com.sispro.sispro.pedidos.repository.PedidoRepository;
import com.sispro.sispro.produccion.dto.AvanceEtapaRequest;
import com.sispro.sispro.produccion.dto.EtapaPedidoResponse;
import com.sispro.sispro.produccion.model.DetalleEtapa;
import com.sispro.sispro.produccion.model.EncargadoEtapa;
import com.sispro.sispro.produccion.model.EtapaProduccion;
import com.sispro.sispro.produccion.repository.DetalleEtapaRepository;
import com.sispro.sispro.produccion.repository.EncargadoEtapaRepository;
import com.sispro.sispro.produccion.repository.EtapaProduccionRepository;
import com.sispro.sispro.servicios.model.Servicio;
import com.sispro.sispro.servicios.repository.ServicioRepository;
import com.sispro.sispro.usuarios.model.Usuario;
import com.sispro.sispro.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProduccionService {

    private final DetalleEtapaRepository detalleEtapaRepository;
    private final EncargadoEtapaRepository encargadoRepository;
    private final EtapaProduccionRepository etapaRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final EstadoPedidoRepository estadoPedidoRepository;
    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;

    public List<EtapaPedidoResponse> listarPorPedido(Long idPedido) {
        if (!pedidoRepository.existsById(idPedido)) {
            throw error(HttpStatus.NOT_FOUND, "Pedido no encontrado");
        }
        List<EtapaPedidoResponse> respuesta = new ArrayList<>();
        for (DetallePedido d : detallePedidoRepository.findByIdPedido(idPedido)) {
            for (DetalleEtapa de : detalleEtapaRepository.findByIdDetalleOrderByOrdenAscIdDetalleEtapaAsc(d.getIdDetalle())) {
                respuesta.add(armar(de, d));
            }
        }
        return respuesta;
    }

    @Transactional
    public EtapaPedidoResponse avanzar(Long idDetalleEtapa, AvanceEtapaRequest req) {
        DetalleEtapa de = detalleEtapaRepository.findById(idDetalleEtapa)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Etapa del pedido no encontrada"));
        DetallePedido detalle = detallePedidoRepository.findById(de.getIdDetalle())
                .orElseThrow(() -> error(HttpStatus.INTERNAL_SERVER_ERROR, "Detalle del pedido no encontrado"));
        Pedido pedido = pedidoRepository.findById(detalle.getIdPedido())
                .orElseThrow(() -> error(HttpStatus.INTERNAL_SERVER_ERROR, "Pedido no encontrado"));

        String estadoPedido = estadoPedidoRepository.findById(pedido.getIdEstado())
                .map(EstadoPedido::getNombre).orElse("");
        if (!"En produccion".equalsIgnoreCase(estadoPedido)) {
            throw error(HttpStatus.CONFLICT, "El pedido debe estar En produccion (estado actual: " + estadoPedido + ")");
        }
        if (req == null || req.estado() == null) {
            throw error(HttpStatus.BAD_REQUEST, "Debe indicar el estado");
        }

        String nuevo = req.estado().trim().toUpperCase();
        if ("EN_PROCESO".equals(nuevo)) {
            if (!"PENDIENTE".equals(de.getEstado())) {
                throw error(HttpStatus.CONFLICT, "Solo se puede iniciar una etapa PENDIENTE (estado actual: " + de.getEstado() + ")");
            }
            if (req.idEncargado() == null) {
                throw error(HttpStatus.BAD_REQUEST, "Debe indicar el encargado");
            }
            EncargadoEtapa enc = encargadoRepository.findById(req.idEncargado())
                    .orElseThrow(() -> error(HttpStatus.BAD_REQUEST, "El encargado no existe"));
            if (!enc.getIdEtapa().equals(de.getIdEtapa())) {
                throw error(HttpStatus.BAD_REQUEST, "Ese encargado no pertenece a esta etapa");
            }
            for (DetalleEtapa otra : detalleEtapaRepository.findByIdDetalleOrderByOrdenAscIdDetalleEtapaAsc(de.getIdDetalle())) {
                if (otra.getOrden() < de.getOrden() && !"TERMINADA".equals(otra.getEstado())) {
                    throw error(HttpStatus.CONFLICT, "Primero deben terminar las etapas anteriores");
                }
            }
            de.setIdEncargado(enc.getIdEncargado());
            de.setEstado("EN_PROCESO");
            de.setFechaInicio(LocalDateTime.now());
        } else if ("TERMINADA".equals(nuevo)) {
            if (!"EN_PROCESO".equals(de.getEstado())) {
                throw error(HttpStatus.CONFLICT, "La etapa debe estar EN_PROCESO para terminarla (estado actual: " + de.getEstado() + ")");
            }
            de.setEstado("TERMINADA");
            de.setFechaFin(LocalDateTime.now());
        } else {
            throw error(HttpStatus.BAD_REQUEST, "Estado no valido. Use EN_PROCESO o TERMINADA");
        }

        if (req.observaciones() != null) {
            de.setObservaciones(req.observaciones());
        }
        detalleEtapaRepository.save(de);

        recalcular(detalle, pedido);
        return armar(de, detalle);
    }

    private void recalcular(DetallePedido detalle, Pedido pedido) {
        List<DetalleEtapa> etapas = detalleEtapaRepository
                .findByIdDetalleOrderByOrdenAscIdDetalleEtapaAsc(detalle.getIdDetalle());
        long terminadas = etapas.stream().filter(e -> "TERMINADA".equals(e.getEstado())).count();
        BigDecimal porcentaje = etapas.isEmpty()
                ? BigDecimal.ZERO
                : BigDecimal.valueOf(terminadas * 100).divide(BigDecimal.valueOf(etapas.size()), 2, RoundingMode.HALF_UP);
        detalle.setPorcentajeAvance(porcentaje);
        detallePedidoRepository.save(detalle);

        List<Long> ids = detallePedidoRepository.findByIdPedido(pedido.getIdPedido())
                .stream().map(DetallePedido::getIdDetalle).toList();
        List<DetalleEtapa> todas = detalleEtapaRepository.findByIdDetalleIn(ids);
        boolean todoTerminado = !todas.isEmpty() && todas.stream().allMatch(e -> "TERMINADA".equals(e.getEstado()));
        if (todoTerminado) {
            estadoPedidoRepository.findFirstByNombreIgnoreCase("Terminado").ifPresent(est -> {
                pedido.setIdEstado(est.getIdEstado());
                pedidoRepository.save(pedido);
            });
        }
    }

    private EtapaPedidoResponse armar(DetalleEtapa de, DetallePedido detalle) {
        String servicio = servicioRepository.findById(detalle.getIdServicio()).map(Servicio::getNombre).orElse("");
        String etapa = etapaRepository.findById(de.getIdEtapa()).map(EtapaProduccion::getNombre).orElse("");
        String encargado = "";
        if (de.getIdEncargado() != null) {
            encargado = encargadoRepository.findById(de.getIdEncargado())
                    .flatMap(e -> usuarioRepository.findById(e.getIdUsuario()))
                    .map(Usuario::getNombre).orElse("");
        }
        return new EtapaPedidoResponse(de.getIdDetalleEtapa(), de.getIdDetalle(), servicio, etapa, de.getOrden(),
                de.getEstado(), encargado, de.getFechaInicio(), de.getFechaFin(), de.getObservaciones());
    }

    private ResponseStatusException error(HttpStatus status, String mensaje) {
        return new ResponseStatusException(status, mensaje);
    }
}