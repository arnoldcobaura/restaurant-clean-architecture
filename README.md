# Restaurant Clean Architecture

Un proyecto de ejemplo que implementa **Clean Architecture** en Java con Spring Boot. El proyecto gestiona pedidos de un restaurante con una estructura de capas bien definida.

## 📋 Descripción del Proyecto

Este proyecto demuestra cómo aplicar los principios de Clean Architecture en una aplicación Spring Boot. Incluye:

- **Gestión de Pedidos**: Crear pedidos con múltiples platos
- **Cálculo automático de totales**: Suma de precios de los platos
- **Arquitectura limpia**: Separación clara de responsabilidades en capas

## 🏗️ Estructura de Capas (Clean Architecture)

```
src/main/java/com/empresa/restaurant_clean_architecture/
│
├── domain/                          # Capa de Dominio (Núcleo del negocio)
│   ├── entities/
│   │   ├── Pedido.java             # Entidad: Pedido
│   │   └── Plato.java              # Entidad: Plato
│   └── repositories/
│       └── PedidoRepository.java    # Interfaz del repositorio (contrato)
│
├── usecases/                        # Capa de Casos de Uso (Lógica de negocio)
│   └── CrearPedidoUseCase.java     # Caso de uso: Crear un pedido
│
├── adapters/                        # Capa de Adaptadores (Interfaces externas)
│   ├── controllers/
│   │   └── PedidoController.java   # Controlador REST
│   ├── persistence/
│   │   └── PedidoRepositoryImpl.java # Implementación del repositorio
│   └── dtos/
│       ├── CrearPedidoRequest.java  # DTO de entrada
│       ├── PedidoResponse.java      # DTO de salida
│       ├── PlatoRequest.java        # DTO de plato (entrada)
│       └── PlatoResponse.java       # DTO de plato (salida)
│
└── frameworks/                      # Capa de Frameworks (Configuración)
    └── DatabaseConfig.java          # Configuración de base de datos
```

## 🎯 Principios de Clean Architecture Aplicados

### 1. **Independencia de Frameworks**
- La lógica de negocio no depende de Spring Boot
- Los casos de uso son clases POJO simples
- Las entidades del dominio no tienen anotaciones de frameworks

### 2. **Testabilidad**
- Las dependencias se inyectan por constructor
- Los casos de uso reciben interfaces, no implementaciones concretas
- Fácil crear mocks para pruebas

### 3. **Independencia de la Base de Datos**
- La interfaz `PedidoRepository` está en el dominio
- La implementación está en los adaptadores
- Cambiar de BD no afecta la lógica de negocio

### 4. **Inversión de Dependencias**
```
Controller → UseCase → Repository (interfaz)
                           ↓
                    RepositoryImpl (implementación)
```
Las capas internas no conocen las externas.

### 5. **Separación de DTOs y Entidades**
- **DTOs** (`CrearPedidoRequest`, `PedidoResponse`): En la capa de adaptadores
- **Entidades** (`Pedido`, `Plato`): En la capa de dominio
- Evita exponer la lógica interna del negocio

## 🚀 Cómo Usar

### Requisitos
- Java 17+
- Maven 3.6+
- Spring Boot 3.5.11

### Instalación

```bash
# Clonar o descargar el proyecto
cd restaurant-clean-architecture

# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

### Crear un Pedido

**Endpoint**: `POST /pedidos`

**Request Body**:
```json
{
  "platos": [
    {
      "nombre": "Pizza Margherita",
      "precio": 12.50
    },
    {
      "nombre": "Pasta Carbonara",
      "precio": 14.00
    },
    {
      "nombre": "Ensalada César",
      "precio": 8.50
    }
  ]
}
```

**Response** (HTTP 201 Created):
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "platos": [
    {
      "nombre": "Pizza Margherita",
      "precio": 12.50
    },
    {
      "nombre": "Pasta Carbonara",
      "precio": 14.00
    },
    {
      "nombre": "Ensalada César",
      "precio": 8.50
    }
  ],
  "total": 35.00
}
```

#### Ejemplos con cURL

**Crear un pedido simple**:
```bash
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "platos": [
      {
        "nombre": "Pizza Margherita",
        "precio": 12.50
      },
      {
        "nombre": "Pasta Carbonara",
        "precio": 14.00
      }
    ]
  }'
```

**Crear un pedido con múltiples platos**:
```bash
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "platos": [
      {
        "nombre": "Pizza Margherita",
        "precio": 12.50
      },
      {
        "nombre": "Pasta Carbonara",
        "precio": 14.00
      },
      {
        "nombre": "Ensalada César",
        "precio": 8.50
      },
      {
        "nombre": "Tiramisu",
        "precio": 6.00
      }
    ]
  }'
```

**Crear un pedido y guardar la respuesta en un archivo**:
```bash
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "platos": [
      {
        "nombre": "Burger Premium",
        "precio": 15.99
      },
      {
        "nombre": "Papas Fritas",
        "precio": 4.50
      }
    ]
  }' \
  -o pedido_response.json
```

**Crear un pedido con salida formateada (pretty print)**:
```bash
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "platos": [
      {
        "nombre": "Sushi Mix",
        "precio": 18.00
      }
    ]
  }' | jq .
```

## 📦 Dependencias Principales

```xml
<!-- Spring Boot Web -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Lombok (Opcional) -->
<dependency>
  <groupId>org.projectlombok</groupId>
  <artifactId>lombok</artifactId>
  <optional>true</optional>
</dependency>

<!-- Spring Boot Test -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-test</artifactId>
  <scope>test</scope>
</dependency>
```

## 🔄 Flujo de Ejecución

```
1. Cliente envía POST /pedidos con CrearPedidoRequest
   ↓
2. PedidoController recibe la solicitud
   ↓
3. Controller llama a CrearPedidoUseCase.ejecutar(request)
   ↓
4. UseCase mapea DTOs a entidades del dominio (Pedido, Plato)
   ↓
5. UseCase llama a PedidoRepository.guardar(pedido)
   ↓
6. PedidoRepositoryImpl persiste el pedido
   ↓
7. UseCase devuelve PedidoResponse
   ↓
8. Controller devuelve ResponseEntity con HTTP 201
```

## 🧪 Próximas Mejoras

- [ ] Implementar persistencia real con JPA/Hibernate
- [ ] Agregar validaciones en los DTOs (@Valid, @NotNull, etc.)
- [ ] Crear tests unitarios para los casos de uso
- [ ] Agregar manejo de excepciones personalizado
- [ ] Implementar logging
- [ ] Agregar documentación Swagger/OpenAPI
- [ ] Crear más casos de uso (obtener pedidos, actualizar, eliminar)

## 📚 Referencias

- [Clean Architecture - Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)

## 📝 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## 👨‍💻 Autor

Proyecto de ejemplo para aprender Clean Architecture con Spring Boot.
