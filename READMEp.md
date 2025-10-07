# Proyecto de Pruebas con Pytest y MySQL

Este proyecto demuestra cómo usar **Pytest** para realizar pruebas de integración con una base de datos **MySQL**.

## Estructura del Proyecto

```
tests_mysql_project/
│── config/
│   └── db_config.py        # Configuración de la conexión a MySQL
│── src/
│   └── db_operations.py    # Operaciones de inserción y consulta
│── tests/
│   └── test_db.py          # Pruebas con Pytest
│── init_db.sql             # Script SQL para crear la BD y tabla
│── requirements.txt        # Dependencias del proyecto
│── README.md               # Documentación
```

## Requisitos

- Python 3.8 o superior
- MySQL Server
- pip (para instalar dependencias)

## Instalación

1. Clona este repositorio o extrae el archivo ZIP.
2. Crea la base de datos y la tabla ejecutando el script SQL:
   ```bash
   mysql -u root -p < init_db.sql
   ```
3. Edita el archivo `config/db_config.py` y ajusta los parámetros de conexión (usuario, contraseña, host).

## Instalación de dependencias

```bash
pip install -r requirements.txt
```

## Ejecutar las pruebas

Para ejecutar todas las pruebas:
```bash
pytest -v
```

Esto correrá los tests y validará la conexión y operaciones básicas en la base de datos.

---

✍️ Autor: Jorge Alfonso Pinzón Meneses
 profe carlos la verdad que pena no estudie lo suficiente una disculpa att jorge 

