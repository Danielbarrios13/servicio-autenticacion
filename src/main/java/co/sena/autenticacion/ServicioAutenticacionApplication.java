package co.sena.autenticacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del servicio web de registro e inicio de sesion.
 * Caso GA7-220501096-AA5-EV01 - SENA ADSO ficha 3336045.
 *
 * @author Daniel Felipe Barrios Joaqui
 */
@SpringBootApplication
public class ServicioAutenticacionApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServicioAutenticacionApplication.class, args);
    }
}
