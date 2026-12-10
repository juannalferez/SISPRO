-- SISPRO: consultas multitabla (MySQL / MariaDB)
-- Solo lectura (SELECT). No modifican ningún dato.
-- Para ejecutar una consulta: pon el cursor en ella y pulsa Ctrl + Enter.
-- Para ejecutar todas: Alt + X (se abre una pestaña de resultados por consulta).

USE sispro;

-- =========================================================
-- A. PEDIDOS Y CLIENTES
-- =========================================================

-- 1. Pedidos con cliente, estado, prioridad y usuario que lo registró (HU-12)
SELECT p.id_pedido,
       c.nombre            AS cliente,
       ep.nombre           AS estado,
       pr.nombre           AS prioridad,
       u.nombre            AS registrado_por,
       p.fecha_solicitud,
       p.fecha_entrega
FROM pedidos p
JOIN clientes c         ON c.id_cliente   = p.id_cliente
JOIN estados_pedido ep  ON ep.id_estado   = p.id_estado
JOIN prioridades pr     ON pr.id_prioridad = p.id_prioridad
JOIN usuarios u         ON u.id_usuario   = p.id_usuario
ORDER BY p.fecha_solicitud DESC;

-- 2. Detalle completo de cada pedido: cliente, servicio, cantidad y avance
SELECT p.id_pedido,
       c.nombre   AS cliente,
       s.nombre   AS servicio,
       dp.cantidad,
       dp.especificaciones,
       dp.porcentaje_avance
FROM pedidos p
JOIN clientes c          ON c.id_cliente  = p.id_cliente
JOIN detalles_pedido dp  ON dp.id_pedido  = p.id_pedido
JOIN servicios s         ON s.id_servicio = dp.id_servicio
ORDER BY p.id_pedido, dp.id_detalle;

-- 3. Pedidos próximos a vencer: entrega en los próximos 7 días y aún no entregados (HU-16)
SELECT p.id_pedido,
       c.nombre AS cliente,
       ep.nombre AS estado,
       p.fecha_entrega,
       DATEDIFF(p.fecha_entrega, CURDATE()) AS dias_restantes
FROM pedidos p
JOIN clientes c        ON c.id_cliente = p.id_cliente
JOIN estados_pedido ep ON ep.id_estado = p.id_estado
WHERE p.fecha_entrega BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 7 DAY)
  AND ep.nombre NOT IN ('Entregado', 'Cancelado')
ORDER BY p.fecha_entrega;

-- 4. Pedidos vencidos: pasó la fecha de entrega y siguen sin entregarse
SELECT p.id_pedido,
       c.nombre AS cliente,
       ep.nombre AS estado,
       p.fecha_entrega,
       DATEDIFF(CURDATE(), p.fecha_entrega) AS dias_de_retraso
FROM pedidos p
JOIN clientes c        ON c.id_cliente = p.id_cliente
JOIN estados_pedido ep ON ep.id_estado = p.id_estado
WHERE p.fecha_entrega < CURDATE()
  AND ep.nombre NOT IN ('Entregado', 'Cancelado')
ORDER BY dias_de_retraso DESC;

-- 5. Cantidad de pedidos por estado (incluye estados sin pedidos)
SELECT ep.nombre AS estado,
       COUNT(p.id_pedido) AS total_pedidos
FROM estados_pedido ep
LEFT JOIN pedidos p ON p.id_estado = ep.id_estado
GROUP BY ep.id_estado, ep.nombre, ep.orden
ORDER BY ep.orden;

-- 6. Cantidad de pedidos por prioridad (incluye prioridades sin pedidos)
SELECT pr.nombre AS prioridad,
       COUNT(p.id_pedido) AS total_pedidos
FROM prioridades pr
LEFT JOIN pedidos p ON p.id_prioridad = pr.id_prioridad
GROUP BY pr.id_prioridad, pr.nombre, pr.nivel
ORDER BY pr.nivel DESC;

-- 7. Pedidos y unidades totales por cliente
SELECT c.nombre AS cliente,
       c.tipo_cliente,
       COUNT(DISTINCT p.id_pedido)   AS pedidos,
       IFNULL(SUM(dp.cantidad), 0)   AS unidades_totales
FROM clientes c
LEFT JOIN pedidos p          ON p.id_cliente = c.id_cliente
LEFT JOIN detalles_pedido dp ON dp.id_pedido = p.id_pedido
GROUP BY c.id_cliente, c.nombre, c.tipo_cliente
ORDER BY pedidos DESC, unidades_totales DESC;

-- 8. Clientes que nunca han hecho un pedido
SELECT c.id_cliente, c.nombre, c.tipo_cliente, c.estado
FROM clientes c
LEFT JOIN pedidos p ON p.id_cliente = c.id_cliente
WHERE p.id_pedido IS NULL;

-- 9. Pedidos registrados por cada usuario
SELECT u.nombre AS usuario,
       COUNT(p.id_pedido) AS pedidos_registrados
FROM usuarios u
LEFT JOIN pedidos p ON p.id_usuario = u.id_usuario
GROUP BY u.id_usuario, u.nombre
ORDER BY pedidos_registrados DESC;

-- 10. Reporte de pedidos por estado y rango de fechas (HU-26). Cambia las fechas a tu gusto
SELECT ep.nombre AS estado,
       COUNT(DISTINCT p.id_pedido) AS pedidos,
       SUM(dp.cantidad)            AS unidades
FROM pedidos p
JOIN estados_pedido ep  ON ep.id_estado = p.id_estado
JOIN detalles_pedido dp ON dp.id_pedido = p.id_pedido
WHERE p.fecha_solicitud BETWEEN '2026-11-01 00:00:00' AND '2026-12-31 23:59:59'
GROUP BY ep.id_estado, ep.nombre, ep.orden
ORDER BY ep.orden;

-- 11. Resumen de pedidos por mes
SELECT DATE_FORMAT(p.fecha_solicitud, '%Y-%m') AS mes,
       COUNT(DISTINCT p.id_pedido)             AS pedidos,
       SUM(dp.cantidad)                        AS unidades
FROM pedidos p
JOIN detalles_pedido dp ON dp.id_pedido = p.id_pedido
GROUP BY DATE_FORMAT(p.fecha_solicitud, '%Y-%m')
ORDER BY mes;

-- =========================================================
-- B. SERVICIOS
-- =========================================================

-- 12. Servicios más solicitados
SELECT s.nombre AS servicio,
       COUNT(dp.id_detalle)       AS veces_pedido,
       IFNULL(SUM(dp.cantidad),0) AS unidades_totales
FROM servicios s
LEFT JOIN detalles_pedido dp ON dp.id_servicio = s.id_servicio
GROUP BY s.id_servicio, s.nombre
ORDER BY veces_pedido DESC, unidades_totales DESC;

-- 13. Cada servicio con sus etapas en orden (HU-10)
SELECT s.nombre AS servicio,
       GROUP_CONCAT(e.nombre ORDER BY se.orden, e.id_etapa SEPARATOR ' > ') AS etapas
FROM servicios s
JOIN servicio_etapa se    ON se.id_servicio = s.id_servicio
JOIN etapas_produccion e  ON e.id_etapa     = se.id_etapa
GROUP BY s.id_servicio, s.nombre;

-- 14. Materiales que necesita cada servicio por unidad (HU-09)
SELECT s.nombre AS servicio,
       m.nombre AS material,
       i.cantidad_requerida,
       m.unidad_medida
FROM servicios s
JOIN insumos_servicio i ON i.id_servicio = s.id_servicio
JOIN materiales m       ON m.id_material = i.id_material
ORDER BY s.nombre, m.nombre;

-- =========================================================
-- C. PRODUCCIÓN: ETAPAS Y ENCARGADOS
-- =========================================================

-- 15. Etapas de cada detalle con su encargado y sus fechas (HU-18, HU-19)
SELECT p.id_pedido,
       s.nombre   AS servicio,
       e.nombre   AS etapa,
       de.orden,
       u.nombre   AS encargado,
       de.estado,
       de.fecha_inicio,
       de.fecha_fin,
       de.observaciones
FROM detalle_etapas de
JOIN detalles_pedido dp   ON dp.id_detalle   = de.id_detalle
JOIN pedidos p            ON p.id_pedido     = dp.id_pedido
JOIN servicios s          ON s.id_servicio   = dp.id_servicio
JOIN etapas_produccion e  ON e.id_etapa      = de.id_etapa
LEFT JOIN encargados_etapa ee ON ee.id_encargado = de.id_encargado
LEFT JOIN usuarios u          ON u.id_usuario    = ee.id_usuario
ORDER BY p.id_pedido, dp.id_detalle, de.orden;

-- 16. Mis etapas pendientes: lo que le falta por hacer a cada usuario (HU-21)
SELECT u.nombre AS encargado,
       e.nombre AS etapa,
       p.id_pedido,
       c.nombre AS cliente,
       de.estado
FROM detalle_etapas de
JOIN encargados_etapa ee  ON ee.id_encargado = de.id_encargado
JOIN usuarios u           ON u.id_usuario    = ee.id_usuario
JOIN etapas_produccion e  ON e.id_etapa      = de.id_etapa
JOIN detalles_pedido dp   ON dp.id_detalle   = de.id_detalle
JOIN pedidos p            ON p.id_pedido     = dp.id_pedido
JOIN clientes c           ON c.id_cliente    = p.id_cliente
WHERE de.estado <> 'TERMINADA'
ORDER BY u.nombre, p.fecha_entrega;

-- 17. Avance de cada pedido como promedio de sus detalles (HU-20)
SELECT p.id_pedido,
       c.nombre AS cliente,
       ep.nombre AS estado,
       COUNT(dp.id_detalle)               AS servicios_en_pedido,
       ROUND(AVG(dp.porcentaje_avance),2) AS avance_promedio
FROM pedidos p
JOIN clientes c         ON c.id_cliente = p.id_cliente
JOIN estados_pedido ep  ON ep.id_estado = p.id_estado
JOIN detalles_pedido dp ON dp.id_pedido = p.id_pedido
GROUP BY p.id_pedido, c.nombre, ep.nombre
ORDER BY p.id_pedido;

-- 18. Tiempo que tomó cada etapa terminada, en minutos
SELECT p.id_pedido,
       e.nombre AS etapa,
       u.nombre AS encargado,
       de.fecha_inicio,
       de.fecha_fin,
       TIMESTAMPDIFF(MINUTE, de.fecha_inicio, de.fecha_fin) AS minutos
FROM detalle_etapas de
JOIN detalles_pedido dp   ON dp.id_detalle   = de.id_detalle
JOIN pedidos p            ON p.id_pedido     = dp.id_pedido
JOIN etapas_produccion e  ON e.id_etapa      = de.id_etapa
LEFT JOIN encargados_etapa ee ON ee.id_encargado = de.id_encargado
LEFT JOIN usuarios u          ON u.id_usuario    = ee.id_usuario
WHERE de.fecha_inicio IS NOT NULL
  AND de.fecha_fin IS NOT NULL
ORDER BY minutos DESC;

-- 19. Tiempo promedio por etapa, en minutos
SELECT e.nombre AS etapa,
       COUNT(*) AS veces_terminada,
       ROUND(AVG(TIMESTAMPDIFF(MINUTE, de.fecha_inicio, de.fecha_fin)), 1) AS minutos_promedio
FROM detalle_etapas de
JOIN etapas_produccion e ON e.id_etapa = de.id_etapa
WHERE de.fecha_inicio IS NOT NULL
  AND de.fecha_fin IS NOT NULL
GROUP BY e.id_etapa, e.nombre
ORDER BY minutos_promedio DESC;

-- 20. Pedidos que todavía tienen alguna etapa sin terminar
SELECT p.id_pedido,
       c.nombre AS cliente,
       ep.nombre AS estado,
       (SELECT COUNT(*)
          FROM detalle_etapas de2
          JOIN detalles_pedido dp2 ON dp2.id_detalle = de2.id_detalle
         WHERE dp2.id_pedido = p.id_pedido
           AND de2.estado <> 'TERMINADA') AS etapas_sin_terminar
FROM pedidos p
JOIN clientes c        ON c.id_cliente = p.id_cliente
JOIN estados_pedido ep ON ep.id_estado = p.id_estado
WHERE EXISTS (SELECT 1
                FROM detalle_etapas de
                JOIN detalles_pedido dp ON dp.id_detalle = de.id_detalle
               WHERE dp.id_pedido = p.id_pedido
                 AND de.estado <> 'TERMINADA');

-- 21. Quién es encargado de cada etapa
SELECT e.nombre AS etapa,
       u.nombre AS encargado,
       ee.fecha_registro
FROM encargados_etapa ee
JOIN etapas_produccion e ON e.id_etapa   = ee.id_etapa
JOIN usuarios u          ON u.id_usuario = ee.id_usuario
ORDER BY e.orden_predeterminado, u.nombre;

-- =========================================================
-- D. INVENTARIO
-- =========================================================

-- 22. Materiales con stock bajo (HU-24)
SELECT m.nombre,
       m.existencia_actual,
       m.stock_minimo,
       m.unidad_medida
FROM materiales m
WHERE m.existencia_actual <= m.stock_minimo
ORDER BY m.nombre;

-- 23. Verificar si alcanzan los materiales para los pedidos en estado Recibido (HU-14)
SELECT p.id_pedido,
       c.nombre AS cliente,
       m.nombre AS material,
       SUM(dp.cantidad * i.cantidad_requerida) AS cantidad_necesaria,
       m.existencia_actual,
       CASE WHEN m.existencia_actual >= SUM(dp.cantidad * i.cantidad_requerida)
            THEN 'SUFICIENTE' ELSE 'INSUFICIENTE' END AS verificacion
FROM pedidos p
JOIN estados_pedido ep   ON ep.id_estado   = p.id_estado
JOIN clientes c          ON c.id_cliente   = p.id_cliente
JOIN detalles_pedido dp  ON dp.id_pedido   = p.id_pedido
JOIN insumos_servicio i  ON i.id_servicio  = dp.id_servicio
JOIN materiales m        ON m.id_material  = i.id_material
WHERE ep.nombre = 'Recibido'
GROUP BY p.id_pedido, c.nombre, m.id_material, m.nombre, m.existencia_actual
ORDER BY p.id_pedido, m.nombre;

-- 24. Historial de movimientos de material con usuario y pedido (HU-25)
SELECT mi.fecha_movimiento,
       mi.tipo,
       m.nombre AS material,
       mi.cantidad,
       m.unidad_medida,
       u.nombre AS usuario,
       dp.id_pedido,
       mi.motivo
FROM movimientos_inventario mi
JOIN materiales m              ON m.id_material = mi.id_material
JOIN usuarios u                ON u.id_usuario  = mi.id_usuario
LEFT JOIN detalles_pedido dp   ON dp.id_detalle = mi.id_detalle
ORDER BY mi.fecha_movimiento DESC;

-- 25. Total de entradas y salidas por material
SELECT m.nombre AS material,
       IFNULL(SUM(CASE WHEN mi.tipo = 'ENTRADA' THEN mi.cantidad END), 0) AS total_entradas,
       IFNULL(SUM(CASE WHEN mi.tipo = 'SALIDA'  THEN mi.cantidad END), 0) AS total_salidas,
       m.existencia_actual
FROM materiales m
LEFT JOIN movimientos_inventario mi ON mi.id_material = m.id_material
GROUP BY m.id_material, m.nombre, m.existencia_actual
ORDER BY m.nombre;

-- 26. Consumo de material por servicio (solo salidas ligadas a pedidos)
SELECT s.nombre AS servicio,
       m.nombre AS material,
       SUM(mi.cantidad) AS cantidad_consumida
FROM movimientos_inventario mi
JOIN materiales m        ON m.id_material = mi.id_material
JOIN detalles_pedido dp  ON dp.id_detalle = mi.id_detalle
JOIN servicios s         ON s.id_servicio = dp.id_servicio
WHERE mi.tipo = 'SALIDA'
GROUP BY s.id_servicio, s.nombre, m.id_material, m.nombre
ORDER BY s.nombre, cantidad_consumida DESC;

-- 27. Consumo de material por cliente
SELECT c.nombre AS cliente,
       m.nombre AS material,
       SUM(mi.cantidad) AS cantidad_consumida
FROM movimientos_inventario mi
JOIN materiales m        ON m.id_material = mi.id_material
JOIN detalles_pedido dp  ON dp.id_detalle = mi.id_detalle
JOIN pedidos p           ON p.id_pedido   = dp.id_pedido
JOIN clientes c          ON c.id_cliente  = p.id_cliente
WHERE mi.tipo = 'SALIDA'
GROUP BY c.id_cliente, c.nombre, m.id_material, m.nombre
ORDER BY c.nombre, cantidad_consumida DESC;

-- =========================================================
-- E. USUARIOS
-- =========================================================

-- 28. Usuarios con sus roles (HU-02)
SELECT u.id_usuario,
       u.nombre,
       u.correo,
       u.estado_cuenta,
       GROUP_CONCAT(r.nombre ORDER BY r.nombre SEPARATOR ', ') AS roles
FROM usuarios u
LEFT JOIN usuario_rol ur ON ur.id_usuario = u.id_usuario
LEFT JOIN roles r        ON r.id_rol      = ur.id_rol
GROUP BY u.id_usuario, u.nombre, u.correo, u.estado_cuenta
ORDER BY u.nombre;

-- =========================================================
-- F. VISTA GENERAL
-- =========================================================

-- 29. Vista general: pedido, cliente, servicio, etapa y encargado en una sola tabla
SELECT p.id_pedido,
       c.nombre   AS cliente,
       pr.nombre  AS prioridad,
       ep.nombre  AS estado_pedido,
       s.nombre   AS servicio,
       dp.cantidad,
       e.nombre   AS etapa,
       de.estado  AS estado_etapa,
       u.nombre   AS encargado
FROM pedidos p
JOIN clientes c          ON c.id_cliente    = p.id_cliente
JOIN prioridades pr      ON pr.id_prioridad = p.id_prioridad
JOIN estados_pedido ep   ON ep.id_estado    = p.id_estado
JOIN detalles_pedido dp  ON dp.id_pedido    = p.id_pedido
JOIN servicios s         ON s.id_servicio   = dp.id_servicio
LEFT JOIN detalle_etapas de   ON de.id_detalle     = dp.id_detalle
LEFT JOIN etapas_produccion e ON e.id_etapa        = de.id_etapa
LEFT JOIN encargados_etapa ee ON ee.id_encargado   = de.id_encargado
LEFT JOIN usuarios u          ON u.id_usuario      = ee.id_usuario
ORDER BY p.id_pedido, dp.id_detalle, de.orden;

-- 30. Clientes con su último pedido y cuántos tiene
SELECT c.nombre AS cliente,
       COUNT(p.id_pedido)     AS total_pedidos,
       MAX(p.fecha_solicitud) AS ultimo_pedido
FROM clientes c
LEFT JOIN pedidos p ON p.id_cliente = c.id_cliente
GROUP BY c.id_cliente, c.nombre
ORDER BY ultimo_pedido DESC;
