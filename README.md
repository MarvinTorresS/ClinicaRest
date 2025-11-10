# Clínica API (REST) — Spring Boot + JPA

API REST para gestionar **Pacientes, Clínicas y Citas**, consumida por la app de escritorio **ClínicaApp (JavaFX)**.  
Incluye CRUD completo y verificación de **disponibilidad de citas** por clínica/fecha/horario.

> **Script de Base de Datos**
>
> En la **raíz del repo** está el archivo **`Script tablas .sql`** con la creación de tablas.  
> **Ejecuta este script antes de levantar la API** y configura las credenciales en `application.properties`.

---

## Tabla de contenidos

- [Tecnologías](#tecnologías)
- [Requisitos](#requisitos)
- [Configuración](#configuración)
  - [Propiedades para MySQL](#propiedades-para-mysql)
  - [Propiedades para PostgreSQL](#propiedades-para-postgresql)
  - [CORS (JavaFX)](#cors-javafx)
- [Cómo ejecutar](#cómo-ejecutar)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Endpoints](#endpoints)
  - [Citas](#citas)
  - [Pacientes](#pacientes)
  - [Clínicas](#clínicas)
- [Ejemplos con cURL](#ejemplos-con-curl)
- [Reglas de negocio](#reglas-de-negocio)
- [Solución de problemas](#solución-de-problemas)
- [Licencia](#licencia)

---

## Tecnologías

- **Java 21**
- **Spring Boot** (Web, JPA)
- **Maven**
- **Hibernate / EclipseLink**
- **JSON** (Jackson)

---

## Requisitos

- JDK 21
- Maven 3.8+
- Motor de BD (MySQL o PostgreSQL)
- Ejecutar **`Script tablas .sql`** (crea el esquema).

---

## Configuración

Crea/ajusta el archivo: `src/main/resources/application.properties`.

### Propiedades para MySQL

```properties
# Server
server.port=8080
server.servlet.context-path=/api

# Datasource
spring.datasource.url=jdbc:mysql://localhost:3306/clinica?useSSL=false&serverTimezone=UTC
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=none      # usamos el script SQL
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.open-in-view=false

# Formato de fechas JSON
spring.mvc.format.date=yyyy-MM-dd
spring.jackson.date-format=yyyy-MM-dd
spring.jackson.serialization.write-dates-as-timestamps=false


server.port=8080
server.servlet.context-path=/api

spring.datasource.url=jdbc:postgresql://localhost:5432/clinica
spring.datasource.username=postgres
spring.datasource.password=tu_password
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.open-in-view=false

spring.mvc.format.date=yyyy-MM-dd
spring.jackson.date-format=yyyy-MM-dd
spring.jackson.serialization.write-dates-as-timestamps=false

CORS (JavaFX)

Si no usas @CrossOrigin en cada controlador, añade un config global:

// src/main/java/com/clinica/config/WebConfig.java
package com.clinica.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry reg) {
        reg.addMapping("/**")
           .allowedOrigins("http://localhost", "http://127.0.0.1")
           .allowedMethods("GET","POST","PUT","DELETE","OPTIONS")
           .allowedHeaders("*");
    }
}






