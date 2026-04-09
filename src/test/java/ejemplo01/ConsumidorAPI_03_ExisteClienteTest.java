package ejemplo01;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.StringReader;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;

public class ConsumidorAPI_03_ExisteClienteTest {

    private static final String BASE_URL = "http://localhost:8080/02_jakartaRESTful_ejemplo/api/clientes";

    @Test
    @DisplayName("Existe el Cliente")
    void existeCliente_clienteExistente_retornaTrue() {
        Client httpClient = ClientBuilder.newClient();

        String respuesta = httpClient
                .target(BASE_URL)
                .path("existe/Luis")
                .request(MediaType.APPLICATION_JSON)
                .get(String.class);

        System.out.println("Respuesta: " + respuesta);

        JsonReader jsonReader = Json.createReader(new StringReader(respuesta));
        JsonObject json = jsonReader.readObject();

        assertThat(json.getBoolean("existe")).isTrue();
        assertThat(json.getString("nombre")).isEqualTo("Luis");
    }

    @Test
    @DisplayName("No existe el Cliente")
    void existeCliente_clienteInexistente_retornaFalse() {
        Client httpClient = ClientBuilder.newClient();

        String respuesta = httpClient
                .target(BASE_URL)
                .path("existe/Pedro")
                .request(MediaType.APPLICATION_JSON)
                .get(String.class);

        System.out.println("Respuesta: " + respuesta);

        JsonReader jsonReader = Json.createReader(new StringReader(respuesta));
        JsonObject json = jsonReader.readObject();

        assertThat(json.getBoolean("existe")).isFalse();
        assertThat(json.getString("nombre")).isEqualTo("Pedro");
    }
}