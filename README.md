# S08_M08_be_AlvarezTitoSebastianAlejandro

# Alvarez Games - Backend API (Spring Boot)

Esta es la API REST desarrollada para la gestión de contactos y soporte de la plataforma Alvarez Games.

## 🛠️ Tecnologías
- **Java 21**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **SQL Server**
- **Lombok**

## 🚀 Características
- Implementación de arquitectura por capas: Controller, Service, Repository y Model.
- Soporte completo de operaciones CRUD (Create, Read, Update, Delete).
- Configuración de CORS para integración con Angular.
- Persistencia inmediata mediante `saveAndFlush`.

## ⚙️ Configuración
1. Asegúrate de tener configurada la base de datos `AlvarezGamesDB` en SQL Server.
2. Ajusta las credenciales en `src/main/resources/application.properties`.
3. Ejecuta el proyecto mediante Maven o tu IDE preferido.
4. La API estará disponible en `http://localhost:8080/api/contactos`.