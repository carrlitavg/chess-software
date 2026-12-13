package software.ulpgc.chess.user.infrastructure.adapters;

import software.ulpgc.chess.user.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.user.architecture.ports.SessionClient;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpSessionClient implements SessionClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpSessionClient(String address) {
        this.address = address;
    }

    @Override
    public String userIdOf(String sessionId) {
        return userIdIn(send(viewRequest(sessionId)));
    }

    private String userIdIn(HttpResponse<String> response) {
        if (response.statusCode() != 200) {
            throw new InvalidSessionException("Invalid session");
        }
        return response.body();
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

    private HttpRequest viewRequest(String sessionId) {
        return HttpRequest.newBuilder(URI.create(address + "/sessions/" + encoded(sessionId)))
                .GET()
                .build();
    }

    private String encoded(String sessionId) {
        return URLEncoder.encode(sessionId, StandardCharsets.UTF_8);
    }
}
