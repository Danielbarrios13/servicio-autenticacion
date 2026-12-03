package co.sena.autenticacion.excepcion;

import co.sena.autenticacion.dto.RespuestaApi;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Convierte las excepciones en respuestas JSON con el codigo HTTP correcto. */
@RestControllerAdvice
public class ManejadorErrores {

    /** Errores de negocio: usuario repetido, credenciales incorrectas, etc. */
    @ExceptionHandler(AutenticacionException.class)
    public ResponseEntity<RespuestaApi> negocio(AutenticacionException e) {
        return ResponseEntity.status(e.getEstado()).body(RespuestaApi.error(e.getMessage()));
    }

    /** Datos que no cumplen las validaciones (campos vacios, longitud...). */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaApi> validacion(MethodArgumentNotValidException e) {
        String mensaje = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity.badRequest().body(RespuestaApi.error(mensaje));
    }

    /** Cuerpo de la peticion ausente o con JSON mal formado. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RespuestaApi> jsonInvalido(HttpMessageNotReadableException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(RespuestaApi.error("El cuerpo de la peticion debe ser un JSON con usuario y contrasena"));
    }
}
