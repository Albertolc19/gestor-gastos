# Gestor de Gastos

Este proyecto lo he desarrollado para seguir practicando los conocimientos que estoy adquiriendo en segundo de DAW y prepararme para mi proyecto de fin de ciclo, EduMatch Asturias.

Mi objetivo era aprender a conectar una página web con un backend en Spring Boot y una base de datos MySQL, aplicando lo que hemos visto en clase sobre controladores, servicios, repositorios y DTO.

## Funcionalidades

- Crear categorías.
- Registrar, consultar, modificar y eliminar ingresos y gastos.
- Filtrar movimientos por tipo y categoría.
- Consultar el total de ingresos, gastos y saldo.

## Tecnologías

Java, Spring Boot, Spring Data JPA, MySQL, Maven, HTML, CSS y JavaScript.

## Cómo ejecutarlo

1. Tener instalado Java (el proyecto está configurado para Java 17) y MySQL.
2. Crear la base de datos con `CREATE DATABASE gestor_gastos;`.
3. Configurar la variable de entorno `DB_PASSWORD` con la contraseña del usuario de MySQL. La configuración actual utiliza el usuario `root` para pruebas locales.
4. Abrir el proyecto en IntelliJ o ejecutar `.\mvnw.cmd spring-boot:run` desde PowerShell.
5. Acceder a `http://localhost:8080/`.

Hibernate está configurado para crear o actualizar las tablas automáticamente.

## Estado

Proyecto educativo en desarrollo. La implementación inicial está preparada y queda pendiente comprobar el funcionamiento completo con MySQL. Está pensado para ejecutarse en local, sin autenticación de usuarios. He contado con orientación de IA durante su desarrollo y he ido revisando y adaptando el código a mis conocimientos.
