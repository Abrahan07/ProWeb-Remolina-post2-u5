# Catálogo de Productos con Carrito - Laboratorio Servlets

Aplicación web Java que implementa un catálogo de productos con búsqueda, filtrado por categoría y carrito de compras almacenado en sesión.

## Tecnologías

- Java 17
- Jakarta Servlet API 6.0
- JSTL 3.0
- Apache Tomcat 10+
- Maven

## Instrucciones de ejecución

1. Clonar el repositorio:
```bash
   git clone https://github.com/Abrahan07/ProWeb-Remolina-post2-u5.git
   cd ProWeb-Remolina-post2-u5
```

2. Compilar el proyecto:
```bash
   mvn clean package
```

3. En IntelliJ IDEA ir a **Run → Edit Configurations → + → Tomcat Server → Local**, en el tab **Deployment** agregar el artefacto `war exploded` y ejecutar.

4. Acceder en el navegador:
```
   http://localhost:8080/catalogo-web/catalogo
```

## Funcionalidades

- Catálogo con 6 productos cargados en memoria
- Búsqueda de productos por nombre
- Filtrado por categoría
- Agregar productos al carrito (sesión HTTP)
- Incremento de cantidad si el producto ya está en el carrito
- Limpiar carrito

## Capturas de pantalla

### Catálogo completo
![Catálogo](capturas/catalogo-completo.png)

### Búsqueda por texto
![Búsqueda](capturas/busqueda.png)

### Filtro por categoría
![Filtro](capturas/filtro-categoria.png)

### Carrito con productos
![Carrito](capturas/carrito-productos.png)

### Carrito vacío después de limpiar
![Carrito vacío](capturas/carrito-vacio.png)
