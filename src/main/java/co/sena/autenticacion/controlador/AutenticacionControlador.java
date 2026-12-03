package co.sena.autenticacion.controlador;

import co.sena.autenticacion.dto.CredencialesRequest;
import co.sena.autenticacion.dto.RespuestaApi;
import co.sena.autenticacion.modelo.Usuario;
import co.sena.autenticacion.servicio.AutenticacionServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Servicio web REST de autenticacion.
 * <ul>
 *   <li>POST /api/auth/registro : crea un usuario (201) o informa que ya existe (409)</li>
 *   <li>POST /api/auth/login    : autenticacion satisfactoria (200) o error en la autenticacion (401)</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/auth")
public class AutenticacionControlador {

    private final AutenticacionServicio servicio;

    public AutenticacionControlador(AutenticacionServicio servicio) {
        this.servicio = servicio;
    }

    /** Registra un usuario nuevo. */
    @PostMapping("/registro")
    public ResponseEntity<RespuestaApi> registrar(@Valid @RequestBody CredencialesRequest datos) {
        Usuario nuevo = servicio.registrar(datos);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RespuestaApi.ok("Usuario registrado correctamente", nuevo.getUsuario()));
    }

    /** Inicia sesion con usuario y contrasena. */
    @PostMapping("/login")
    public ResponseEntity<RespuestaApi> iniciarSesion(@Valid @RequestBody CredencialesRequest datos) {
        Usuario usuario = servicio.autenticar(datos);
        return ResponseEntity.ok(RespuestaApi.ok("Autenticacion satisfactoria. Bienvenido, " + usuario.getUsuario(),
                usuario.getUsuario()));
    }
}
