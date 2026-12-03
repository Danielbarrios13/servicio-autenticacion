package co.sena.autenticacion.servicio;

import co.sena.autenticacion.dto.CredencialesRequest;
import co.sena.autenticacion.excepcion.AutenticacionException;
import co.sena.autenticacion.modelo.Usuario;
import co.sena.autenticacion.repositorio.UsuarioRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Reglas de negocio del registro y del inicio de sesion.
 */
@Service
public class AutenticacionServicio {

    /** Mensaje unico para credenciales invalidas: no revela si el usuario existe. */
    public static final String ERROR_AUTENTICACION = "Error en la autenticacion: usuario o contrasena incorrectos";

    private final UsuarioRepositorio repositorio;
    private final BCryptPasswordEncoder cifrador = new BCryptPasswordEncoder();

    public AutenticacionServicio(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Registra un usuario nuevo guardando su contrasena cifrada.
     *
     * @throws AutenticacionException 409 si el usuario ya existe
     */
    public Usuario registrar(CredencialesRequest datos) {
        String nombre = datos.usuario().trim();
        if (repositorio.existsByUsuarioIgnoreCase(nombre)) {
            throw new AutenticacionException(HttpStatus.CONFLICT, "El usuario '" + nombre + "' ya esta registrado");
        }
        return repositorio.save(new Usuario(nombre, cifrador.encode(datos.contrasena())));
    }

    /**
     * Verifica usuario y contrasena.
     *
     * @return el usuario autenticado
     * @throws AutenticacionException 401 si el usuario no existe o la contrasena no coincide
     */
    public Usuario autenticar(CredencialesRequest datos) {
        Usuario usuario = repositorio.findByUsuarioIgnoreCase(datos.usuario().trim())
                .orElseThrow(() -> new AutenticacionException(HttpStatus.UNAUTHORIZED, ERROR_AUTENTICACION));
        // Se compara la contrasena recibida contra el hash guardado
        if (!cifrador.matches(datos.contrasena(), usuario.getContrasena())) {
            throw new AutenticacionException(HttpStatus.UNAUTHORIZED, ERROR_AUTENTICACION);
        }
        return usuario;
    }
}
