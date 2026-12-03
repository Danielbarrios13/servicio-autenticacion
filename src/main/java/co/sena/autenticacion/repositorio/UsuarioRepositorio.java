package co.sena.autenticacion.repositorio;

import co.sena.autenticacion.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Acceso a datos de la tabla usuarios (Spring Data genera la implementacion). */
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    /** Busca un usuario por su nombre, sin distinguir mayusculas. */
    Optional<Usuario> findByUsuarioIgnoreCase(String usuario);

    /** Indica si ya existe un usuario con ese nombre. */
    boolean existsByUsuarioIgnoreCase(String usuario);
}
