package software.ulpgc.chess.matches.infrastructure.adapters;

import com.google.gson.JsonParser;
import software.ulpgc.chess.matches.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.matches.architecture.ports.SessionClient;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpSessionClient implements SessionClient {
    private final String loginAddress;
    private final String userAddress;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpSessionClient(String loginAddress, String userAddress) {
        this.loginAddress = loginAddress;
        this.userAddress = userAddress;
    }

    @Override
    public String playerIdOf(String sessionId) {
        return playerIdIn(bodyOf(get(userAddress + "/users/" + encoded(userIdOf(sessionId)))));
    }

    private String userIdOf(String sessionId) {
        return bodyOf(get(loginAddress + "/sessions/" + encoded(sessionId)));
    }

    private String playerIdIn(String user) {
        return JsonParser.parseString(user).getAsJsonObject().get("playerId").getAsString();
    }

    private String bodyOf(HttpResponse<String> response) {
        if (response.statusCode() != 200) {
            throw new InvalidSessionException("Invalid session");
        }
        return response.body();
    }

    private HttpResponse<String> get(String url) {
        try {
            return client.send(HttpRequest.newBuilder(URI.create(url)).GET().build(), HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private String encoded(String text) {
        return URLEncoder.encode(text, StandardCharsets.UTF_8);
    }
}
