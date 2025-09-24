

## Ejecutar pruebas unitarias (JUnit 5)

1. Asegúrate de crear la base de datos `happyfeet` y ejecutar `database/schema.sql` y `database/data.sql`.
2. Configura las credenciales en `src/main/resources/application.properties` o modifica `DBConnection`.
3. Ejecuta con Maven:

```bash
mvn clean test
```

Las pruebas realizan operaciones reales contra la base de datos (integración ligera).
