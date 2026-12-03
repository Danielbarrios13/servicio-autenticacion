package co.sena.autenticacion.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

/**
 * Formato unico de respuesta del servicio, tanto para exitos como para errores.
 *
 * @param exito   true si la operacion fue satisfactoria
 * @param mensaje mensaje legible para el usuario
 * @param usuario nombre del usuario involucrado (se omite si no aplica)
 * @param fecha   momento de la respuesta
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RespuestaApi(boolean exito, String mensaje, String usuario, LocalDateTime fecha) {

    public static RespuestaApi ok(String mensaje, String usuario) {
        return new RespuestaApi(true, mensaje, usuario, LocalDateTime.now());
    }

    public static RespuestaApi error(String mensaje) {
        return new RespuestaApi(false, mensaje, null, LocalDateTime.now());
    }
}
