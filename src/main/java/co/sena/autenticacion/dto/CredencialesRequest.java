package co.sena.autenticacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Datos que recibe el servicio para registrar o autenticar: usuario y contrasena.
 *
 * @param usuario    nombre de usuario (4 a 40 caracteres: letras, numeros, punto o guion bajo)
 * @param contrasena contrasena en texto plano (minimo 8 caracteres, viaja solo en la peticion)
 */
public record CredencialesRequest(
        @NotBlank(message = "El usuario es obligatorio")
        @Size(min = 4, max = 40, message = "El usuario debe tener entre 4 y 40 caracteres")
        @Pattern(regexp = "^[A-Za-z0-9._]+$", message = "El usuario solo admite letras, numeros, punto y guion bajo")
        String usuario,

        @NotBlank(message = "La contrasena es obligatoria")
        @Size(min = 8, max = 64, message = "La contrasena debe tener entre 8 y 64 caracteres")
        String contrasena) {
}
