# 🧩 PFG_Actividad_5 — Microservicio Comercial–Cliente

Microservicio desarrollado en **Spring Boot 3**, **Java 21** y **MySQL**, que gestiona la relación entre **comerciales, clientes y pedidos**.  
Incluye documentación de endpoints con **Swagger UI** y arquitectura basada en servicios REST.

---

## 🚀 Tecnologías utilizadas

- ☕ **Java 21**  
- 🌱 **Spring Boot 3.4.2**  
- 🗄️ **Spring Data JPA (Hibernate)**  
- 🧩 **ModelMapper** para conversión DTO ↔️ Entity  
- 🐬 **MySQL 8**  
- 📘 **Swagger UI (Springdoc OpenAPI 2.6.0)**  
- 🧰 **Maven** como gestor de dependencias  

---

## ⚙️ Configuración del proyecto

Archivo `application.properties` de ejemplo:

```properties
spring.application.name=30_Comercial_Cliente
server.port=9003

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/ventasbbdd_2025?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=1234

spring.jpa.generate-ddl=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true

| Método     | Endpoint                                | Descripción                              |
| ---------- | --------------------------------------- | ---------------------------------------- |
| **POST**   | `/jefecomercial/alta`                   | Da de alta un nuevo comercial            |
| **DELETE** | `/jefecomercial/eliminar/{idComercial}` | Elimina un comercial por ID              |
| **GET**    | `/jefecomercial/uno/{idComercial}`      | Busca un comercial concreto              |
| **GET**    | `/jefecomercial/bycliente/{idCliente}`  | Lista comerciales asociados a un cliente |
| **GET**    | `/jefecomercial/sinpedidos`             | Muestra los comerciales sin pedidos      |


src/main/java/micoservicio/
 ├── configuracion/
 │   └── PedidosConfiguration.java
 ├── modelo/
 │   ├── dto/
 │   ├── entities/
 │   ├── service/
 │   └── repository/
 └── restcontroller/
     ├── ClienterestController.java
     ├── ComercialrestController.java
     └── PedidorestController.java

{
  "nombre": "Andrés",
  "apellido1": "Morales",
  "apellido2": "García",
  "comision": 0.12
}

{
  "idComercial": 14,
  "nombre": "Andrés",
  "apellido1": "Morales",
  "apellido2": "García",
  "comision": 0.12
}

🧾 Autor

Proyecto: PFG_Actividad_5
Tema: Microservicio Comercial–Cliente
Desarrollado por: PeterAdans

Repositorio: https://github.com/PeterAdans/PFG_Actividad_5
