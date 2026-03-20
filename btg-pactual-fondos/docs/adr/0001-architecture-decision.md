# ADR 0001: Arquitectura Hexagonal con Spring Boot WebFlux

## Estado
Aceptada

## Contexto

BTG Pactual requiere una plataforma robusta para gestión de fondos de inversión con:
- Autenticación segura con JWT
- Manejo reactivo de transacciones
- Escalabilidad horizontal
- Mantenibilidad a largo plazo

## Decisión

Se adopta **arquitectura hexagonal (puertos y adaptadores)** con **Spring Boot 3.2 WebFlux** y **MongoDB** como base de datos NoSQL.

### Justificación

1. **Arquitectura Hexagonal**: Separación clara de responsabilidades (dominio, aplicación, infraestructura, presentación) facilita testing y mantenimiento.

2. **Spring Boot WebFlux**: Programación reactiva permite manejar múltiples conexiones simultáneas con menos recursos.

3. **MongoDB**: Base de datos NoSQL flexible para documentos, ideal para transacciones de fondos con estructura variable.

4. **Java 21**: Última versión LTS con características modernas (records, sealed classes, pattern matching).

## Consecuencias

### Positivas
- Código testeable y desacoplado
- Escalabilidad reactiva
- Fácil integración de nuevos adaptadores
- Documentación clara mediante capas

### Negativas
- Curva de aprendizaje más pronunciada
- Complejidad inicial mayor
- Requiere disciplina en el equipo

## Alternativas Consideradas

1. **Arquitectura Monolítica Tradicional**: Rechazada por menor escalabilidad
2. **Microservicios**: Rechazada por complejidad operacional prematura
3. **Node.js + Express**: Rechazada por requerimiento de Java

## Referencias

- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [Spring WebFlux](https://spring.io/projects/spring-webflux)
- [Domain-Driven Design](https://www.domainlanguage.com/ddd/)
