package co.sena.autenticacion;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Pruebas de integracion de los dos servicios web. */
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class AutenticacionControladorTest {

    @Autowired
    private MockMvc mvc;

    private static final String JSON = "{\"usuario\":\"%s\",\"contrasena\":\"%s\"}";

    private void registrar(String u, String c) throws Exception {
        mvc.perform(post("/api/auth/registro").contentType(MediaType.APPLICATION_JSON).content(JSON.formatted(u, c)));
    }

    @Test
    void registroExitosoDevuelve201() throws Exception {
        mvc.perform(post("/api/auth/registro").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("daniel.barrios", "Sena2026*")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.exito").value(true));
    }

    @Test
    void usuarioRepetidoDevuelve409() throws Exception {
        registrar("daniel.barrios", "Sena2026*");
        mvc.perform(post("/api/auth/registro").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("daniel.barrios", "OtraClave123")))
                .andExpect(status().isConflict());
    }

    @Test
    void loginCorrectoDevuelveAutenticacionSatisfactoria() throws Exception {
        registrar("daniel.barrios", "Sena2026*");
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("daniel.barrios", "Sena2026*")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensaje").value("Autenticacion satisfactoria. Bienvenido, daniel.barrios"));
    }

    @Test
    void contrasenaIncorrectaDevuelveError401() throws Exception {
        registrar("daniel.barrios", "Sena2026*");
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("daniel.barrios", "ClaveMala99")))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.exito").value(false));
    }

    @Test
    void usuarioInexistenteDevuelveError401() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("no.existe", "Sena2026*")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void datosInvalidosDevuelven400() throws Exception {
        mvc.perform(post("/api/auth/registro").contentType(MediaType.APPLICATION_JSON)
                        .content(JSON.formatted("ab", "123")))
                .andExpect(status().isBadRequest());
    }
}
