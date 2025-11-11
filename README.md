# Lab-DespliegueCloud - MongoDB Atlas (GlassFish)

Laboratorio de despliegue en la nube utilizando **GlassFish 7.0.5**, **JDK 21**, **Maven 3.9.11** y **MongoDB Atlas** como base de datos NoSQL.

## Tecnologías usadas
- Jakarta EE 10
- EclipseLink NoSQL (MongoDB)
- RESTful API (JAX-RS)
- GlassFish Server 7.0.5

## Cómo ejecutar
1. Configura tu conexión MongoDB Atlas en `persistence.xml`.
2. Compila el proyecto:
   ```bash
   mvn clean package
