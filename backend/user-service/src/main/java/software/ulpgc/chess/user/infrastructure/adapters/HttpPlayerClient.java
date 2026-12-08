package software.ulpgc.chess.user.infrastructure.adapters;

import software.ulpgc.chess.user.architecture.ports.PlayerClient;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpPlayerClient implements PlayerClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpPlayerClient(String address) {
        this.address = address;
    }

    @Override
    public String create(String name) {
        return send(createRequest(name)).body();
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private HttpRequest createRequest(String name) {
        return HttpRequest.newBuilder(URI.create(address + "/players?name=" + encoded(name)))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();
    }

    private String encoded(String name) {
        return URLEncoder.encode(name, StandardCharsets.UTF_8);
    }
}
