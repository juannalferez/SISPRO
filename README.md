# SISPRO

Sistema de Gestión de Producción y Pedidos. Permite registrar clientes y pedidos, seguir la producción por etapas y controlar el inventario de materiales en empresas que producen bajo pedido. Se usa como caso de estudio SHADDAY ANILLADOS S.A.S., una empresa de encuadernación y acabados gráficos, pero el sistema está pensado para cualquier empresa con producción.

Proyecto de formación del Tecnólogo en Análisis y Desarrollo de Software (SENA).

## Módulos

- Clientes
- Servicios
- Pedidos
- Producción (etapas configurables)
- Inventario (materiales, stock y movimientos)

Quedan fuera de alcance la facturación, los cobros, los pagos y la contabilidad.

## Estado actual

Funcionando en el backend:
- Clientes
- Servicios
- Materiales, insumos por servicio y movimientos de inventario
- Pedidos: crear, consultar, cambiar estado, verificar materiales e iniciar producción (descuenta materiales y registra los movimientos)
- Producción: etapas, encargados por etapa, etapas de cada servicio y avance de cada etapa del pedido

El frontend en HTML es un prototipo con datos de ejemplo. Todavía no está conectado al backend. En Pedidos incluye el botón "Avisar al cliente", que abre WhatsApp con el mensaje ya escrito cuando el pedido está listo (sin API).

## Tecnologías

- Backend: Java 21 con Spring Boot (Web, JPA, Validation, Lombok)
- Base de datos: MySQL (XAMPP y phpMyAdmin)
- Frontend: HTML, CSS y JavaScript
- Diseño: Figma
- Gestión del proyecto: Kanban personal
- Diagramas: draw.io

## Estructura del repositorio

```
sispro/
├── src/          Código del backend (Spring Boot), organizado por módulo
├── Database/     Script de la base de datos (sispro.sql, 16 tablas)
├── Docs/         Documentación del proyecto
├── Frontend/     Prototipo en HTML (login, dashboard y módulo Pedidos)
└── pom.xml
```

## Cómo ejecutarlo

### 1. Base de datos

1. Abre XAMPP e inicia MySQL. En este proyecto usa el puerto **3307**.
2. Entra a phpMyAdmin y crea una base de datos llamada `sispro`.
3. Importa el archivo `Database/sispro.sql`.

### 2. Backend

El proyecto se conecta a `localhost:3307`, a la base `sispro`, con el usuario `root` y sin contraseña. Esos datos están en `src/main/resources/application.properties`.

Desde la carpeta del proyecto:

```
mvnw.cmd spring-boot:run
```

En Linux o Mac se usa `./mvnw spring-boot:run`.

### 3. Frontend

Abre `Frontend/index.html` en el navegador. Los pedidos nuevos se guardan en el propio navegador mientras no esté conectado al backend.

## Documentación

En la carpeta `Docs` están:

- Historias de usuario (Backlog)
- Metodología de desarrollo
- Modelo de datos
- MR (modelo relacional)
- Diccionario de datos
- Evidencias de gestión básica de la base de datos
- Arquitectura de SISPRO con el Modelo C4
- Wireframes de Figma

La base de datos se exportó desde phpMyAdmin.

## Autor

Juan Manuel Alferez Amado · Ficha 3410706 · SENA, Tecnólogo en Análisis y Desarrollo de Software
