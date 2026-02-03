import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TvdbCliente {
    private final String token;
    private final HttpClient client;

    public TvdbCliente(String token) {
        this.token = token;
        this.client = HttpClient.newHttpClient();
    }

    public String get(String endpoint) throws Exception {
        String sanitizedEndpoint = endpoint.replace(" ", "%20");
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(TvdbConfig.BASE_URL + sanitizedEndpoint))
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .GET()
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
}