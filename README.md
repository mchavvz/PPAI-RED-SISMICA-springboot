# Sismica Backend - Migrated to Spring Boot

Proyecto esqueleto generado a partir del dominio de la aplicación Flask.

Carpetas principales:
- src/main/java/com/example/domain : entidades JPA
- src/main/java/com/example/repository : interfaces JpaRepository
- src/main/java/com/example/service : servicios (lógica de negocio)
- src/main/java/com/example/controller : endpoints REST

Ejecutar:
- `mvn spring-boot:run` (necesitas Maven y Java 17+)

Nota: revisá las entidades y campos para ajustarlos exactamente a tu modelo Python original.


Testing:
get ordenes
curl -X GET "http://localhost:8080/api/ordenes"
