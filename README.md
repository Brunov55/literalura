# LiterAlura - Catálogo de Libros

LiterAlura es una aplicación de consola Java que permite a los usuarios buscar libros a través de la API Gutendex, registrarlos en una base de datos local y realizar diversas consultas sobre los datos almacenados. Este proyecto fue desarrollado como parte del desafío de formación Backend LiterAlura.

## 🚀 Características

- **Buscar libros por título**: Consulta la API Gutendex y recupera información detallada del libro.
- **Persistencia en Base de Datos**: Guarda automáticamente los libros y autores buscados en una base de datos PostgreSQL.
- **Listar libros registrados**: Muestra todos los libros almacenados en la base de datos local.
- **Listar autores registrados**: Muestra una lista de todos los autores cuyos libros han sido registrados.
- **Filtrar autores vivos por año**: Permite encontrar autores que estaban vivos en un año específico.
- **Filtrar libros por idioma**: Lista los libros registrados por su código de idioma (ej: en, es, fr, pt).

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 4.0.2**
- **Spring Data JPA**
- **PostgreSQL**
- **Jackson** (para el procesamiento de JSON)
- **Gutendex API**
- **Maven** (Gestión de dependencias)

## 📋 Prerrequisitos

Para ejecutar este proyecto, necesitarás:
- **JDK 17** o superior.
- **Maven** 3.6 o superior.
- **PostgreSQL** instalado y en ejecución.

## ⚙️ Configuración

La aplicación requiere variables de entorno para conectarse a la base de datos PostgreSQL. Puedes configurarlas en tu sistema o crear un perfil de Spring.

Variables requeridas:
- `DB_HOST`: Host de la base de datos (ej: localhost).
- `DB_NAME`: Nombre de la base de datos.
- `DB_USER`: Usuario de PostgreSQL.
- `DB_PASSWORD`: Contraseña del usuario.

El archivo `application.properties` está configurado de la siguiente manera:
```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
```

## 🏃 Cómo ejecutar

1. Clona el repositorio.
2. Asegúrate de tener PostgreSQL configurado y las variables de entorno definidas.
3. Compila el proyecto con Maven:
   ```bash
   mvn clean install
   ```
4. Ejecuta la aplicación:
   ```bash
   mvn spring-boot:run
   ```

## 📖 Uso

Al iniciar la aplicación, se mostrará el siguiente menú interactivo en la consola:

```text
Elige una opcion:
1) Buscar libro por titulo
2) Listar libros registrados
3) Listar Autores registrados
4) Listar Autores vivos en un ano determinado
5) Listar libros por idioma
0) Salir
```

Simplemente ingresa el número de la opción deseada y sigue las instrucciones en pantalla.

---
Proyecto desarrollado como parte del desafío de formación Backend **LiterAlura**.
