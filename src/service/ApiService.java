package service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.*;

public class ApiService {
    private static final String API_KEY = "6f89f33d4ea35fcc2b584069";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public double getTaxaConversao(String moedaOrigem, String moedaDestino)
            throws IOException, InterruptedException {

        String url = BASE_URL + API_KEY + "/pair/" + moedaOrigem + "/" + moedaDestino;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro na API: código " + response.statusCode());
        }

        JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();
        String resultado = jsonObject.get("result").getAsString();

        if (!"success".equals(resultado)) {
            String erro = jsonObject.get("error-type").getAsString();
            throw new IOException("Erro: " + erro);
        }

        return jsonObject.get("conversion_rate").getAsDouble();
    }
}