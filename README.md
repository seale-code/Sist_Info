# Sistema de Administracion de Tienda

Proyecto Java con Spring Boot, MySQL y Thymeleaf para administrar productos, stock y ventas.

## Tecnologias

- Java 8
- Spring Boot 2.7
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML + CSS

## Funciones incluidas

- Login y registro de administradores
- Dashboard con resumen de inventario
- Agregar, editar y eliminar productos
- Control de stock minimo
- Registro de ventas con descuento automatico de stock
- Registro de compras con aumento automatico de stock
- Persistencia en MySQL

## Configuracion de base de datos

1. Instala MySQL.
2. Crea una base de datos llamada `admin_tienda` o deja que Spring la cree automaticamente.
3. Revisa usuario y clave en `src/main/resources/application.properties`.

Por defecto:

```properties
spring.datasource.username=root
spring.datasource.password=
```

## Ejecutar

Con Maven instalado:

```bash
mvn spring-boot:run
```

Luego abre:

```text
http://localhost:8080
```

## Acceso administrador

El sistema crea automaticamente un usuario administrador inicial:

```text
Usuario: admin@tienda.com
Clave: admin123
```

Puedes registrar nuevos administradores desde `/registro`.
