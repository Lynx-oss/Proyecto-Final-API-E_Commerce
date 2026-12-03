# API E-Commerce — Proyecto Final Java Back-End

API REST para gestión de productos y pedidos de un e-commerce, desarrollada con **Spring Boot**, **Spring Data JPA**, **Bean Validation** y **MySQL**.

---

## Tecnologías utilizadas

* **Java 17**
* **Spring Boot 4.2.0** (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`)
* **MySQL / MariaDB** (`mysql-connector-j`)
* **Maven** (incluye wrapper `./mvnw`)

---

## Estructura del proyecto

```text
src/main/java/com/example/Api_Proyecto_FinalEcommerce/
├── ApiProyectoFinalEcommerceApplication.java
├── config/
│   ├── CorsConfig.java
│   └── DatosIniciales.java
├── excepciones/
│   ├── GlobalExceptionHandler.java
│   ├── PedidoNoEncontradoException.java
│   ├── ProductoNoEncontradoException.java
│   └── StockInsuficienteException.java
├── pedidos/
│   ├── ItemPedidoRequest.java
│   ├── LineaPedido.java
│   ├── Pedido.java
│   ├── PedidoController.java
│   ├── PedidoRepository.java
│   ├── PedidoRequest.java
│   └── PedidoService.java
└── productos/
    ├── Producto.java
    ├── ProductoController.java
    ├── ProductoRepository.java
    └── ProductoService.java
```

---

## Requisitos previos y configuración de base de datos

1. Tener instalado **Java 17** (o superior) y un servidor **MySQL** o **MariaDB** corriendo en `localhost:3306`.
2. La configuración en `src/main/resources/application.properties` crea automáticamente la base `ecommerce` y sus tablas al iniciar (`createDatabaseIfNotExist=true` y `spring.jpa.hibernate.ddl-auto=update`):
   * `DB_USER` (por defecto: `root`)
   * `DB_PASSWORD` (por defecto: vacío)
3. Si la tabla de productos está vacía al arrancar, `DatosIniciales` carga 5 productos de ejemplo automáticamente.

---

## Cómo ejecutar el proyecto

### Con usuario `root` sin contraseña
```bash
./mvnw spring-boot:run
```

### Indicando usuario y contraseña de MySQL/MariaDB
```bash
DB_USER=tu_usuario DB_PASSWORD=tu_password ./mvnw spring-boot:run
```

La API quedará disponible en `http://localhost:8080`.

### Ejecutar pruebas
```bash
./mvnw test
```

---

## Endpoints disponibles

### Productos (`/products`)

| Método | Ruta | Descripción | Códigos HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/products` | Lista todos los productos (`{ "products": [...], "total": n }`) | `200 OK` |
| `GET` | `/products/{id}` | Obtiene un producto por su ID | `200 OK`, `404 Not Found`, `400 Bad Request` |
| `GET` | `/products/search?nombre=...` | Busca productos cuyo nombre contenga el texto indicado | `200 OK` |
| `POST` | `/products` | Crea un nuevo producto | `201 Created`, `400 Bad Request` |
| `PUT` | `/products/{id}` | Actualiza un producto existente | `200 OK`, `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/products/{id}` | Elimina un producto por su ID | `204 No Content`, `404 Not Found` |

**Ejemplo de body para `POST /products` y `PUT /products/{id}`:**
```json
{
  "title": "Auriculares",
  "description": "Auriculares inalámbricos",
  "price": 12500.0,
  "thumbnail": "https://placehold.co/300x300?text=Auriculares",
  "stock": 15
}
```

### Pedidos (`/orders`)

| Método | Ruta | Descripción | Códigos HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/orders` | Lista todos los pedidos realizados | `200 OK` |
| `GET` | `/orders/{id}` | Obtiene un pedido por su ID | `200 OK`, `404 Not Found`, `400 Bad Request` |
| `POST` | `/orders` | Crea un pedido, valida stock y descuenta unidades | `201 Created`, `400 Bad Request`, `404 Not Found`, `409 Conflict` |

**Ejemplo de body para `POST /orders`:**
```json
{
  "items": [
    {
      "productoId": 1,
      "cantidad": 2
    }
  ]
}
```

---

## Manejo de errores y validaciones

* Validación automática con `@Valid` sobre los campos (`@NotBlank`, `@Positive`, `@Min`, `@NotEmpty`).
* Manejo centralizado mediante `@RestControllerAdvice` en `GlobalExceptionHandler`:
  * `404 Not Found`: cuando no existe el producto o pedido solicitado.
  * `409 Conflict`: cuando se solicita una cantidad mayor al stock disponible (`StockInsuficienteException`).
  * `400 Bad Request`: datos inválidos, JSON malformado o parámetros con formato numérico incorrecto.
