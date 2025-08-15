package servicio;

import excepciones.ApiKeyNoDisponible;
import modelo.Divisa;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultarDivisa {
    public Divisa consultaDivisa(String divisaOrigen, String divisaDestino, double cantidad) {
        String ApiKey = key.ApiKey.getApiKey();
        if (ApiKey ==null || ApiKey.isBlank()) {
            throw new ApiKeyNoDisponible("No se encontró La API Key en el archivo de configuración");
        }
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + ApiKey + "/pair/"+ divisaOrigen +"/" + divisaDestino +"/" + cantidad);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();
        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Divisa.class);
        }catch (Exception e) {
            throw new RuntimeException("Error al consultar divisa: " + e.getMessage());
        }
    }
}
