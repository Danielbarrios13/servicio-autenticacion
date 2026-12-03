package co.sena.autenticacion.excepcion;

import org.springframework.http.HttpStatus;

/** Error de negocio con el codigo HTTP que debe devolver el servicio. */
public class AutenticacionException extends RuntimeException {

    private final HttpStatus estado;

    public AutenticacionException(HttpStatus estado, String mensaje) {
        super(mensaje);
        this.estado = estado;
    }

    public HttpStatus getEstado() { return estado; }
}
