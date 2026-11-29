-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3307
-- Tiempo de generación: 22-11-2026 a las 01:12:39
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `sispro`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

CREATE TABLE `clientes` (
  `id_cliente` bigint(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `tipo_cliente` varchar(20) NOT NULL,
  `documento` varchar(20) DEFAULT NULL,
  `nit` varchar(20) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `direccion` varchar(150) DEFAULT NULL,
  `estado` varchar(20) NOT NULL,
  `fecha_registro` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`id_cliente`, `nombre`, `tipo_cliente`, `documento`, `nit`, `telefono`, `correo`, `direccion`, `estado`, `fecha_registro`) VALUES
(1, 'Juan Perez', 'PERSONA', '123456789', NULL, '3001234567', NULL, NULL, 'ACTIVO', '2026-11-16 22:14:03');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalles_pedido`
--

CREATE TABLE `detalles_pedido` (
  `id_detalle` bigint(20) NOT NULL,
  `id_pedido` bigint(20) NOT NULL,
  `id_servicio` bigint(20) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `especificaciones` varchar(255) DEFAULT NULL,
  `porcentaje_avance` decimal(5,2) NOT NULL DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `detalles_pedido`
--

INSERT INTO `detalles_pedido` (`id_detalle`, `id_pedido`, `id_servicio`, `cantidad`, `especificaciones`, `porcentaje_avance`) VALUES
(1, 1, 1, 50, 'Tapa azul', 0.00),
(2, 2, 1, 600, NULL, 0.00),
(3, 3, 1, 10, NULL, 100.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle_etapas`
--

CREATE TABLE `detalle_etapas` (
  `id_detalle_etapa` bigint(20) NOT NULL,
  `id_detalle` bigint(20) NOT NULL,
  `id_etapa` bigint(20) NOT NULL,
  `id_encargado` bigint(20) DEFAULT NULL,
  `orden` int(11) NOT NULL,
  `estado` varchar(20) NOT NULL,
  `fecha_inicio` datetime DEFAULT NULL,
  `fecha_fin` datetime DEFAULT NULL,
  `observaciones` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `detalle_etapas`
--

INSERT INTO `detalle_etapas` (`id_detalle_etapa`, `id_detalle`, `id_etapa`, `id_encargado`, `orden`, `estado`, `fecha_inicio`, `fecha_fin`, `observaciones`) VALUES
(1, 3, 1, 1, 1, 'TERMINADA', '2026-11-16 22:41:30', '2026-11-16 22:41:40', 'Corte listo'),
(2, 3, 2, 2, 1, 'TERMINADA', '2026-11-16 22:41:35', '2026-11-16 22:41:47', NULL),
(3, 3, 3, 3, 2, 'TERMINADA', '2026-11-16 22:41:53', '2026-11-16 22:41:58', NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `encargados_etapa`
--

CREATE TABLE `encargados_etapa` (
  `id_encargado` bigint(20) NOT NULL,
  `id_usuario` bigint(20) NOT NULL,
  `id_etapa` bigint(20) NOT NULL,
  `fecha_registro` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `encargados_etapa`
--

INSERT INTO `encargados_etapa` (`id_encargado`, `id_usuario`, `id_etapa`, `fecha_registro`) VALUES
(1, 1, 1, '2026-11-16 22:40:33'),
(2, 1, 2, '2026-11-16 22:40:39'),
(3, 1, 3, '2026-11-16 22:40:44');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estados_pedido`
--

CREATE TABLE `estados_pedido` (
  `id_estado` bigint(20) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `orden` int(11) NOT NULL,
  `activo` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `estados_pedido`
--

INSERT INTO `estados_pedido` (`id_estado`, `nombre`, `orden`, `activo`) VALUES
(1, 'Recibido', 1, 1),
(2, 'En produccion', 2, 1),
(3, 'Terminado', 3, 1),
(4, 'Entregado', 4, 1),
(5, 'Cancelado', 5, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `etapas_produccion`
--

CREATE TABLE `etapas_produccion` (
  `id_etapa` bigint(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `orden_predeterminado` int(11) DEFAULT NULL,
  `activa` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `etapas_produccion`
--

INSERT INTO `etapas_produccion` (`id_etapa`, `nombre`, `descripcion`, `orden_predeterminado`, `activa`) VALUES
(1, 'Corte', 'Corte de hojas', 1, 1),
(2, 'Impresion', 'Impresion de hojas', 2, 1),
(3, 'Anillado', 'Anillado del cuaderno', 3, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `insumos_servicio`
--

CREATE TABLE `insumos_servicio` (
  `id_insumo_servicio` bigint(20) NOT NULL,
  `id_servicio` bigint(20) NOT NULL,
  `id_material` bigint(20) NOT NULL,
  `cantidad_requerida` decimal(12,3) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `insumos_servicio`
--

INSERT INTO `insumos_servicio` (`id_insumo_servicio`, `id_servicio`, `id_material`, `cantidad_requerida`) VALUES
(1, 1, 1, 1.000),
(2, 1, 2, 100.000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `materiales`
--

CREATE TABLE `materiales` (
  `id_material` bigint(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `unidad_medida` varchar(30) NOT NULL,
  `stock_minimo` decimal(12,2) NOT NULL DEFAULT 0.00,
  `existencia_actual` decimal(12,2) NOT NULL DEFAULT 0.00,
  `fecha_actualizacion` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `materiales`
--

INSERT INTO `materiales` (`id_material`, `nombre`, `unidad_medida`, `stock_minimo`, `existencia_actual`, `fecha_actualizacion`) VALUES
(1, 'Espiral', 'unidad', 100.00, 940.00, '2026-11-16 22:41:02'),
(2, 'Hojas', 'unidad', 1000.00, 44000.00, '2026-11-16 22:41:02');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `movimientos_inventario`
--

CREATE TABLE `movimientos_inventario` (
  `id_movimiento` bigint(20) NOT NULL,
  `id_material` bigint(20) NOT NULL,
  `id_usuario` bigint(20) NOT NULL,
  `id_detalle` bigint(20) DEFAULT NULL,
  `tipo` varchar(20) NOT NULL,
  `cantidad` decimal(12,3) NOT NULL,
  `motivo` varchar(255) DEFAULT NULL,
  `fecha_movimiento` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `movimientos_inventario`
--

INSERT INTO `movimientos_inventario` (`id_movimiento`, `id_material`, `id_usuario`, `id_detalle`, `tipo`, `cantidad`, `motivo`, `fecha_movimiento`) VALUES
(1, 1, 1, 1, 'SALIDA', 50.000, 'Inicio de produccion del pedido 1', '2026-11-16 22:31:10'),
(2, 2, 1, 1, 'SALIDA', 5000.000, 'Inicio de produccion del pedido 1', '2026-11-16 22:31:10'),
(3, 1, 1, 3, 'SALIDA', 10.000, 'Inicio de produccion del pedido 3', '2026-11-16 22:41:02'),
(4, 2, 1, 3, 'SALIDA', 1000.000, 'Inicio de produccion del pedido 3', '2026-11-16 22:41:02');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedidos`
--

CREATE TABLE `pedidos` (
  `id_pedido` bigint(20) NOT NULL,
  `id_cliente` bigint(20) NOT NULL,
  `id_usuario` bigint(20) NOT NULL,
  `id_estado` bigint(20) NOT NULL,
  `id_prioridad` bigint(20) NOT NULL,
  `fecha_solicitud` datetime NOT NULL,
  `fecha_entrega` date DEFAULT NULL,
  `observaciones` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `pedidos`
--

INSERT INTO `pedidos` (`id_pedido`, `id_cliente`, `id_usuario`, `id_estado`, `id_prioridad`, `fecha_solicitud`, `fecha_entrega`, `observaciones`) VALUES
(1, 1, 1, 2, 2, '2026-11-16 22:24:22', '2026-11-30', 'Pedido de prueba'),
(2, 1, 1, 1, 3, '2026-11-16 22:26:31', NULL, NULL),
(3, 1, 1, 3, 2, '2026-11-16 22:40:54', NULL, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `prioridades`
--

CREATE TABLE `prioridades` (
  `id_prioridad` bigint(20) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `nivel` int(11) NOT NULL,
  `activo` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `prioridades`
--

INSERT INTO `prioridades` (`id_prioridad`, `nombre`, `nivel`, `activo`) VALUES
(1, 'Baja', 1, 1),
(2, 'Normal', 2, 1),
(3, 'Alta', 3, 1),
(4, 'Urgente', 4, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `roles`
--

CREATE TABLE `roles` (
  `id_rol` bigint(20) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `descripcion` varchar(150) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `roles`
--

INSERT INTO `roles` (`id_rol`, `nombre`, `descripcion`) VALUES
(1, 'Administrador', 'Acceso total al sistema');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `servicios`
--

CREATE TABLE `servicios` (
  `id_servicio` bigint(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `activo` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `servicios`
--

INSERT INTO `servicios` (`id_servicio`, `nombre`, `descripcion`, `activo`) VALUES
(1, 'Cuaderno anillado', 'Cuaderno con espiral', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `servicio_etapa`
--

CREATE TABLE `servicio_etapa` (
  `id_servicio_etapa` bigint(20) NOT NULL,
  `id_servicio` bigint(20) NOT NULL,
  `id_etapa` bigint(20) NOT NULL,
  `orden` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `servicio_etapa`
--

INSERT INTO `servicio_etapa` (`id_servicio_etapa`, `id_servicio`, `id_etapa`, `orden`) VALUES
(1, 1, 1, 1),
(2, 1, 2, 1),
(3, 1, 3, 2);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id_usuario` bigint(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `correo` varchar(100) NOT NULL,
  `contrasena_hash` varchar(255) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `estado_cuenta` varchar(20) NOT NULL,
  `intentos_fallidos` int(11) NOT NULL DEFAULT 0,
  `bloqueado_hasta` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id_usuario`, `nombre`, `correo`, `contrasena_hash`, `telefono`, `estado_cuenta`, `intentos_fallidos`, `bloqueado_hasta`) VALUES
(1, 'Administrador', 'admin@sispro.local', 'PENDIENTE', NULL, 'ACTIVO', 0, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario_rol`
--

CREATE TABLE `usuario_rol` (
  `id_usuario_rol` bigint(20) NOT NULL,
  `id_usuario` bigint(20) NOT NULL,
  `id_rol` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `usuario_rol`
--

INSERT INTO `usuario_rol` (`id_usuario_rol`, `id_usuario`, `id_rol`) VALUES
(1, 1, 1);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD PRIMARY KEY (`id_cliente`),
  ADD UNIQUE KEY `documento` (`documento`),
  ADD UNIQUE KEY `nit` (`nit`);

--
-- Indices de la tabla `detalles_pedido`
--
ALTER TABLE `detalles_pedido`
  ADD PRIMARY KEY (`id_detalle`),
  ADD KEY `id_pedido` (`id_pedido`),
  ADD KEY `id_servicio` (`id_servicio`);

--
-- Indices de la tabla `detalle_etapas`
--
ALTER TABLE `detalle_etapas`
  ADD PRIMARY KEY (`id_detalle_etapa`),
  ADD KEY `id_detalle` (`id_detalle`),
  ADD KEY `id_encargado` (`id_encargado`),
  ADD KEY `fk_detalle_etapas_etapa` (`id_etapa`);

--
-- Indices de la tabla `encargados_etapa`
--
ALTER TABLE `encargados_etapa`
  ADD PRIMARY KEY (`id_encargado`),
  ADD KEY `id_usuario` (`id_usuario`),
  ADD KEY `id_etapa` (`id_etapa`);

--
-- Indices de la tabla `estados_pedido`
--
ALTER TABLE `estados_pedido`
  ADD PRIMARY KEY (`id_estado`);

--
-- Indices de la tabla `etapas_produccion`
--
ALTER TABLE `etapas_produccion`
  ADD PRIMARY KEY (`id_etapa`);

--
-- Indices de la tabla `insumos_servicio`
--
ALTER TABLE `insumos_servicio`
  ADD PRIMARY KEY (`id_insumo_servicio`),
  ADD KEY `id_servicio` (`id_servicio`),
  ADD KEY `id_material` (`id_material`);

--
-- Indices de la tabla `materiales`
--
ALTER TABLE `materiales`
  ADD PRIMARY KEY (`id_material`);

--
-- Indices de la tabla `movimientos_inventario`
--
ALTER TABLE `movimientos_inventario`
  ADD PRIMARY KEY (`id_movimiento`),
  ADD KEY `id_material` (`id_material`),
  ADD KEY `id_usuario` (`id_usuario`),
  ADD KEY `id_detalle` (`id_detalle`);

--
-- Indices de la tabla `pedidos`
--
ALTER TABLE `pedidos`
  ADD PRIMARY KEY (`id_pedido`),
  ADD KEY `id_cliente` (`id_cliente`),
  ADD KEY `id_usuario` (`id_usuario`),
  ADD KEY `id_estado` (`id_estado`),
  ADD KEY `id_prioridad` (`id_prioridad`);

--
-- Indices de la tabla `prioridades`
--
ALTER TABLE `prioridades`
  ADD PRIMARY KEY (`id_prioridad`);

--
-- Indices de la tabla `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`id_rol`),
  ADD UNIQUE KEY `nombre` (`nombre`);

--
-- Indices de la tabla `servicios`
--
ALTER TABLE `servicios`
  ADD PRIMARY KEY (`id_servicio`);

--
-- Indices de la tabla `servicio_etapa`
--
ALTER TABLE `servicio_etapa`
  ADD PRIMARY KEY (`id_servicio_etapa`),
  ADD KEY `id_servicio` (`id_servicio`),
  ADD KEY `id_etapa` (`id_etapa`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id_usuario`),
  ADD UNIQUE KEY `correo` (`correo`);

--
-- Indices de la tabla `usuario_rol`
--
ALTER TABLE `usuario_rol`
  ADD PRIMARY KEY (`id_usuario_rol`),
  ADD KEY `id_usuario` (`id_usuario`),
  ADD KEY `id_rol` (`id_rol`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `clientes`
--
ALTER TABLE `clientes`
  MODIFY `id_cliente` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `detalles_pedido`
--
ALTER TABLE `detalles_pedido`
  MODIFY `id_detalle` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `detalle_etapas`
--
ALTER TABLE `detalle_etapas`
  MODIFY `id_detalle_etapa` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `encargados_etapa`
--
ALTER TABLE `encargados_etapa`
  MODIFY `id_encargado` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `estados_pedido`
--
ALTER TABLE `estados_pedido`
  MODIFY `id_estado` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `etapas_produccion`
--
ALTER TABLE `etapas_produccion`
  MODIFY `id_etapa` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `insumos_servicio`
--
ALTER TABLE `insumos_servicio`
  MODIFY `id_insumo_servicio` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `materiales`
--
ALTER TABLE `materiales`
  MODIFY `id_material` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `movimientos_inventario`
--
ALTER TABLE `movimientos_inventario`
  MODIFY `id_movimiento` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `pedidos`
--
ALTER TABLE `pedidos`
  MODIFY `id_pedido` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `prioridades`
--
ALTER TABLE `prioridades`
  MODIFY `id_prioridad` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `roles`
--
ALTER TABLE `roles`
  MODIFY `id_rol` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `servicios`
--
ALTER TABLE `servicios`
  MODIFY `id_servicio` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `servicio_etapa`
--
ALTER TABLE `servicio_etapa`
  MODIFY `id_servicio_etapa` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id_usuario` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `usuario_rol`
--
ALTER TABLE `usuario_rol`
  MODIFY `id_usuario_rol` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `detalles_pedido`
--
ALTER TABLE `detalles_pedido`
  ADD CONSTRAINT `detalles_pedido_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedidos` (`id_pedido`),
  ADD CONSTRAINT `detalles_pedido_ibfk_2` FOREIGN KEY (`id_servicio`) REFERENCES `servicios` (`id_servicio`);

--
-- Filtros para la tabla `detalle_etapas`
--
ALTER TABLE `detalle_etapas`
  ADD CONSTRAINT `detalle_etapas_ibfk_1` FOREIGN KEY (`id_detalle`) REFERENCES `detalles_pedido` (`id_detalle`),
  ADD CONSTRAINT `detalle_etapas_ibfk_2` FOREIGN KEY (`id_encargado`) REFERENCES `encargados_etapa` (`id_encargado`),
  ADD CONSTRAINT `fk_detalle_etapas_etapa` FOREIGN KEY (`id_etapa`) REFERENCES `etapas_produccion` (`id_etapa`);

--
-- Filtros para la tabla `encargados_etapa`
--
ALTER TABLE `encargados_etapa`
  ADD CONSTRAINT `encargados_etapa_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  ADD CONSTRAINT `encargados_etapa_ibfk_2` FOREIGN KEY (`id_etapa`) REFERENCES `etapas_produccion` (`id_etapa`);

--
-- Filtros para la tabla `insumos_servicio`
--
ALTER TABLE `insumos_servicio`
  ADD CONSTRAINT `insumos_servicio_ibfk_1` FOREIGN KEY (`id_servicio`) REFERENCES `servicios` (`id_servicio`),
  ADD CONSTRAINT `insumos_servicio_ibfk_2` FOREIGN KEY (`id_material`) REFERENCES `materiales` (`id_material`);

--
-- Filtros para la tabla `movimientos_inventario`
--
ALTER TABLE `movimientos_inventario`
  ADD CONSTRAINT `movimientos_inventario_ibfk_1` FOREIGN KEY (`id_material`) REFERENCES `materiales` (`id_material`),
  ADD CONSTRAINT `movimientos_inventario_ibfk_2` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  ADD CONSTRAINT `movimientos_inventario_ibfk_3` FOREIGN KEY (`id_detalle`) REFERENCES `detalles_pedido` (`id_detalle`);

--
-- Filtros para la tabla `pedidos`
--
ALTER TABLE `pedidos`
  ADD CONSTRAINT `pedidos_ibfk_1` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id_cliente`),
  ADD CONSTRAINT `pedidos_ibfk_2` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  ADD CONSTRAINT `pedidos_ibfk_3` FOREIGN KEY (`id_estado`) REFERENCES `estados_pedido` (`id_estado`),
  ADD CONSTRAINT `pedidos_ibfk_4` FOREIGN KEY (`id_prioridad`) REFERENCES `prioridades` (`id_prioridad`);

--
-- Filtros para la tabla `servicio_etapa`
--
ALTER TABLE `servicio_etapa`
  ADD CONSTRAINT `servicio_etapa_ibfk_1` FOREIGN KEY (`id_servicio`) REFERENCES `servicios` (`id_servicio`),
  ADD CONSTRAINT `servicio_etapa_ibfk_2` FOREIGN KEY (`id_etapa`) REFERENCES `etapas_produccion` (`id_etapa`);

--
-- Filtros para la tabla `usuario_rol`
--
ALTER TABLE `usuario_rol`
  ADD CONSTRAINT `usuario_rol_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  ADD CONSTRAINT `usuario_rol_ibfk_2` FOREIGN KEY (`id_rol`) REFERENCES `roles` (`id_rol`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
