# ArenaGG – proyecto base

Gestor de torneos de eSports para practicar **relaciones entre entidades** con Spring Boot, JPA, Thymeleaf (Bootstrap) y H2.

Las 8 entidades ya tienen su CRUD completo (servicio, controlador y vistas Thymeleaf con Bootstrap), pero **ninguna está relacionada**.
Los comentarios `// PASO` y `// ACTIVIDAD` dentro de cada entidad indican qué relación se agrega.

## Ejecutar
1. Abrir la carpeta en IntelliJ como proyecto Maven.
2. Ejecutar `ArenaggApplication`.
3. Abrir http://localhost:9090

| Qué | URL |
|---|---|
| Inicio | http://localhost:9090 |
| Consola H2 | http://localhost:9090/h2-console (JDBC URL: `jdbc:h2:file:./data/arenadb`, usuario `sa`, sin contraseña) |

Para empezar con una base limpia: detener la aplicación y borrar la carpeta `data`.
