# Servicio web de registro e inicio de sesión

Evidencia **GA7-220501096-AA5-EV01 · Diseño y desarrollo de servicios web – caso** · SENA ADSO ficha 3336045
**Aprendiz:** Daniel Felipe Barrios Joaqui

Servicio REST que recibe un **usuario** y una **contraseña**:
- si la autenticación es correcta responde *"Autenticacion satisfactoria"*;
- si no, responde *"Error en la autenticacion"*.

## Diseño

```
Cliente (Postman / front-end)
        │  JSON
        ▼
AutenticacionControlador   → expone los endpoints REST
        ▼
AutenticacionServicio      → reglas: usuario único, BCrypt, verificación de credenciales
        ▼
UsuarioRepositorio (JPA)   → tabla usuarios (H2 en memoria)
```

| Capa | Clase | Responsabilidad |
|---|---|---|
| Modelo | `Usuario` | Entidad: id, usuario (único), hash de la contraseña, fecha de registro |
| DTO | `CredencialesRequest`, `RespuestaApi` | Entrada validada y formato único de respuesta |
| Repositorio | `UsuarioRepositorio` | Consultas por nombre de usuario |
| Servicio | `AutenticacionServicio` | Registrar y autenticar |
| Controlador | `AutenticacionControlador` | Endpoints `/api/auth/registro` y `/api/auth/login` |
| Errores | `ManejadorErrores` | Convierte excepciones en JSON con el código HTTP correcto |

**Seguridad:** la contraseña se guarda cifrada con **BCrypt**; ante un fallo se usa el mismo mensaje tanto si el usuario no existe como si la contraseña es incorrecta, para no revelar qué usuarios existen.

## Endpoints

| Método | Ruta | Cuerpo | Respuestas |
|---|---|---|---|
| POST | `/api/auth/registro` | `{"usuario":"daniel.barrios","contrasena":"Sena2026*"}` | **201** registrado · **409** usuario ya existe · **400** datos inválidos |
| POST | `/api/auth/login` | `{"usuario":"daniel.barrios","contrasena":"Sena2026*"}` | **200** autenticación satisfactoria · **401** error en la autenticación · **400** datos inválidos |

Ejemplo de respuesta correcta:
```json
{ "exito": true, "mensaje": "Autenticacion satisfactoria. Bienvenido, daniel.barrios", "usuario": "daniel.barrios", "fecha": "2026-12-03T17:05:12" }
```
Ejemplo de error:
```json
{ "exito": false, "mensaje": "Error en la autenticacion: usuario o contrasena incorrectos", "fecha": "2026-12-03T17:05:20" }
```

Validaciones: usuario de 4 a 40 caracteres (letras, números, punto y guion bajo); contraseña de 8 a 64 caracteres.

## Ejecutar

Requisitos: JDK 17 y Maven.

```bash
mvn spring-boot:run      # servicio en http://localhost:8081
mvn test                 # 6 pruebas automáticas
```

Tecnologías: Java 17, Spring Boot 3.3 (Web, Data JPA, Validation), Spring Security Crypto (BCrypt), H2, JUnit 5.
