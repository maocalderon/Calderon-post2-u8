# Calderon-post2-u8 - Inventario con CQRS

Post-Contenido 2 - Unidad 8 | Patrones Arquitectonicos II
Ingenieria de Sistemas - UDES 2026

## Descripcion

Sistema de gestion de inventario usando el patron CQRS (Command Query Responsibility Segregation). Se separan completamente las operaciones de escritura (Commands) de las de lectura (Queries). El stack de escritura usa una entidad de dominio rica con logica de negocio. El stack de lectura usa un modelo optimizado (ProductoView) con campos calculados como estadoStock.

## Diagrama del flujo CQRS

```
                   +-----------------------------+
                   |      ProductoController      |
                   +-----------------------------+
                    /                           \
       COMMAND side/                             \QUERY side
                  /                               \
  +--------------+                     +--------------------+
  | Comandos     |                     | Queries            |
  | (inmutables) |                     | (inmutables)       |
  +--------------+                     +--------------------+
         |                                       |
  +--------------+                     +--------------------+
  | Command      |                     | Query Handlers     |
  | Handlers     |                     | (solo lectura)     |
  +--------------+                     +--------------------+
         |                                       |
  +------+----------+               +-----------+------+
  | ProductoWrite   |               | ProductoRead     |
  | Repository      |               | Repository       |
  +-----------------+               +------------------+
         |                                   |
         +---------------+-------------------+
                         |
                 +-------+-------+
                 | ProductoJpa   |
                 | Entity (H2)   |
                 +---------------+

Los CommandHandlers no leen. Los QueryHandlers no escriben.
```

## Estructura de paquetes

```
domain/Producto.java             <- entidad rica (solo command side)
domain/ProductoId.java
domain/StockInsuficienteException.java
command/AgregarProductoCommand, ActualizarStockCommand, EliminarProductoCommand
command/handler/AgregarProductoHandler, ActualizarStockHandler, EliminarProductoHandler
command/repository/ProductoWriteRepository
query/BuscarProductoQuery, ListarProductosQuery
query/model/ProductoView         <- modelo de lectura con estadoStock
query/handler/BuscarProductoQueryHandler, ListarProductosQueryHandler
query/repository/ProductoReadRepository
adapter/persistence/ProductoJpaEntity, ProductoJpaRepository, ProductoRepositoryAdapter
adapter/web/ProductoController, GlobalExceptionHandler
```

## Como ejecutar

```bash
mvn clean package -DskipTests
mvn spring-boot:run
```

Aplicacion en http://localhost:8080

## Endpoints

¿

## Pruebas con curl

```bash
# Crear producto (201)
curl -v -X POST http://localhost:8080/api/inventario/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Laptop Lenovo","categoria":"Computadores","precioUnitario":2800000,"stockInicial":10}'

# Listar con estadoStock
curl http://localhost:8080/api/inventario/productos

# Incrementar stock
curl -v -X PATCH http://localhost:8080/api/inventario/productos/{id}/stock \
  -H "Content-Type: application/json" \
  -d '{"delta":5,"motivo":"compra"}'

# Error stock insuficiente (400)
curl -v -X PATCH http://localhost:8080/api/inventario/productos/{id}/stock \
  -H "Content-Type: application/json" \
  -d '{"delta":-999,"motivo":"venta"}'

# Solo disponibles
curl "http://localhost:8080/api/inventario/productos?soloDisponibles=true"
```

captures 
![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)

*Patrones de Diseno de Software - Ingenieria de Sistemas, UDES 2026*
