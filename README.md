
# Microservicios Clientes y Cuentas

Levantar todo con:
sh levantar.sh

Servicios:
Cliente: http://localhost:8081
Cuenta: http://localhost:8082

# Clientes & Cuentas – Microservicios Spring Boot

Proyecto de evaluación técnica basado en arquitectura de microservicios usando **Spring Boot**, **Docker** y **PostgreSQL**.

---

## Arquitectura

El sistema está compuesto por **3 contenedores Docker**:

1. **PostgreSQL** (Base de datos)
2. **cliente-service** (CRUD de clientes + paginación)
3. **cuenta-service** (CRUD de cuentas bancarias + paginación)

```
clientes-cuentas-microservices
│── cliente-service
│── cuenta-service
│── docker-compose.yml
│── levantar.sh
│── README.md
```

---

##  Tecnologías

- Java 21
- Spring Boot 3.2
- Spring Data JPA
- PostgreSQL
- Docker & Docker Compose
- Maven

---

##  Puertos

| Servicio          | Puerto |
|-------------------|--------|
| Cliente Service   | 8081   |
| Cuenta Service    | 8082   |
| PostgreSQL        | 5432   |

---

##  Levantar el proyecto (1 SOLO PASO)

### Requisitos
- Docker Desktop instalado y en ejecución

### Comando
Desde la **raíz del proyecto**:

```bash
docker compose up --build
```

 **No se necesita ejecutar Maven manualmente**.

---

##  Endpoints disponibles

### Cliente Service – `http://localhost:8081`

| Método | Endpoint              | Descripción |
|------|-----------------------|-------------|
| POST | `/clientes`           | Crear cliente |
| GET  | `/clientes`           | Listar clientes (paginado) |
| GET  | `/clientes/{id}`      | Obtener cliente |
| PUT  | `/clientes/{id}`      | Actualizar cliente |
| DELETE | `/clientes/{id}`    | Eliminar cliente |

Ejemplo paginación:
```
/clientes?page=0&size=5
```

---

### Cuenta Service – `http://localhost:8082`

| Método | Endpoint              | Descripción |
|------|-----------------------|-------------|
| POST | `/cuentas`            | Crear cuenta |
| GET  | `/cuentas`            | Listar cuentas (paginado) |
| GET  | `/cuentas/{id}`       | Obtener cuenta |
| PUT  | `/cuentas/{id}`       | Actualizar cuenta |
| DELETE | `/cuentas/{id}`     | Eliminar cuenta |

Ejemplo:
```
/cuentas?page=0&size=5
```

---

## Relación Cliente – Cuenta

Cada **Cuenta Bancaria** pertenece a un **Cliente** mediante:

```java
clienteId
```

Permite consultar las cuentas asociadas a un cliente.

---

##  Reporte

- Se puede obtener el listado de cuentas filtradas por cliente usando:
```
/cuentas?clienteId={idCliente}
```

---

##  Pruebas

- Se incluye colección Postman
- Validaciones con `@NotNull`, `@NotBlank`, `@Size`
- Manejo por capas:
  - Controller
  - Service
  - Repository
  - Entity
  - DTO

---

