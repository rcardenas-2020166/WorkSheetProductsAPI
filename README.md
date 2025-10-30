# API de Productos (Spring Boot 3 + JPA/Hibernate + Oracle)

Proyecto REST para gestionar productos con arquitectura por capas simple, cliente HTTP de demostración y verificación de salud de BD.

## Requisitos
- Java 17
- Maven 3.9+
- Oracle (XE/Free u otra edición) accesible en tu host

## Instalación y ejecución
1) Clonar o abrir el proyecto
2) Configurar Oracle en `src/main/resources/application.properties` (URL/usuario/password)
3) Asegurar el puerto deseado (por defecto: `server.port=8081`)
4) Ejecutar:
```bash
mvn spring-boot:run
```
Abrir: `http://localhost:8081/api/products`

## Configuración principal (`application.properties`)
```properties
server.port=8081
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
spring.datasource.username=umg
spring.datasource.password=umg123
spring.datasource.driver-class-name=oracle.jdbc.driver.OracleDriver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.application.name=com.rodrigocardenas.umg.apiprogramacion
spring.devtools.restart.enabled=true
```

### Secuencia requerida en Oracle
Para la PK de `Product` se usa `PRODUCT_SEQ`:
```sql
CREATE SEQUENCE PRODUCT_SEQ START WITH 1 INCREMENT BY 1 NOCACHE;
```

## Endpoints
- GET `/api/products` → lista productos
- GET `/api/products/{id}` → detalle
- POST `/api/products` → crea
- PUT `/api/products/{id}` → actualiza
- DELETE `/api/products/{id}` → elimina

Ejemplos cURL
```bash
curl http://localhost:8081/api/products

curl -X POST http://localhost:8081/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Keyboard","price":99.9,"active":"Y"}'

curl http://localhost:8081/api/products/1
```

## Arquitectura del proyecto
- `models/Product`: Entidad JPA `@Entity` mapeada a la tabla `PRODUCTS` (PK con `@SequenceGenerator` → `PRODUCT_SEQ`).
- `repository/ProductRepository`: Interfaz `JpaRepository<Product, Integer>`; Spring Data genera la implementación CRUD automáticamente.
- `controller/ProductController`: Controlador REST que expone CRUD y delega en el repositorio.
- `config/HttpClientConfig`: Define un bean `RestTemplate` para consumo HTTP.
- `client/ProductApiClient`: Cliente HTTP de demo (no visual) que hace GET/POST/GET y muestra resultados con `System.out.println`.
- `infrastructure/DbHealthPoller`: Poll de salud a BD cada 30s usando `JdbcTemplate` (SELECT 1 FROM dual).
- `Application`: Arranque de Spring Boot, `@EnableScheduling` y `CommandLineRunner` para ejecutar la demo del cliente al iniciar.

## Cómo funciona JPA aquí (resumen)
- Spring Data JPA (Hibernate) mapea la clase `Product` a la tabla `PRODUCTS`.
- `JpaRepository` aporta CRUD sin escribir SQL; Hibernate traduce operaciones a sentencias SQL.
- `ddl-auto=update` crea/ajusta la tabla/columnas según la entidad (entornos productivos suelen usar migraciones: Flyway/Liquibase).

## Cliente HTTP de demostración
Al iniciar, un `CommandLineRunner` invoca `ProductApiClient.demoCalls()`:
1) GET `/api/products`
2) POST `/api/products` con un producto ejemplo
3) GET `/api/products/{id}` del creado

Salida visible en consola con `System.out.println`.

## Troubleshooting
- ORA-12541 (no listener): Verifica que el listener de Oracle esté arriba (puerto 1521).
- ORA-01109 (database not open): Abre la BD o espera a que termine de iniciar.
- Driver: Si ves advertencias con `oracle.jdbc.driver.OracleDriver`, usa `oracle.jdbc.OracleDriver`.
- Esquema: Si Hibernate no puede crear secuencias/tablas, crea `PRODUCT_SEQ` manualmente (ver arriba) y revisa permisos.

## Notas
- Puerto del API configurable con `server.port`.
- Si quieres añadir una capa `service` para lógica de negocio, se puede integrar fácilmente entre controller y repository.

