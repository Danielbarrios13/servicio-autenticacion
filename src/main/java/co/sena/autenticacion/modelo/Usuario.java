package co.sena.autenticacion.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad que representa a un usuario registrado en el sistema.
 * La contrasena nunca se guarda en texto plano: se almacena su hash BCrypt.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre de usuario unico con el que se inicia sesion. */
    @Column(nullable = false, unique = true, length = 40)
    private String usuario;

    /** Hash BCrypt de la contrasena. */
    @Column(nullable = false, length = 100)
    private String contrasena;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    protected Usuario() {
        // Constructor requerido por JPA
    }

    public Usuario(String usuario, String contrasenaCifrada) {
        this.usuario = usuario;
        this.contrasena = contrasenaCifrada;
    }

    public Long getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
}
