package software.ulpgc.chess.matches.infrastructure.adapters;

import com.google.gson.JsonParser;
import software.ulpgc.chess.matches.architecture.domain.InvalidMoveException;
import software.ulpgc.chess.matches.architecture.ports.GameClient;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpGameClient implements GameClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpGameClient(String address) {
        this.address = address;
    }

    @Override
    public String create() {
        return send(createRequest()).body();
    }

    @Override
    public String view(String gameId) {
        return send(viewRequest(gameId)).body();
    }

    @Override
    public String move(String gameId, String from, String to, String promotion) {
        HttpResponse<String> response = send(moveRequest(gameId, from, to, promotion));
        if (response.statusCode() == 400) {
            throw new InvalidMoveException("Invalid move: " + from + " " + to);
        }
        return statusOf(response.body());
    }

    @Override
    public boolean hasMatingMaterial(String gameId, String color) {
        return Boolean.parseBoolean(send(materialRequest(gameId, color)).body());
    }

    private String statusOf(String report) {
        return JsonParser.parseString(report).getAsJsonObject().get("status").getAsString();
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

    private HttpRequest createRequest() {
        return HttpRequest.newBuilder(URI.create(address + "/v2/games"))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();
    }

    private HttpRequest viewRequest(String gameId) {
        return HttpRequest.newBuilder(URI.create(address + "/v2/games/" + gameId))
                .GET()
                .build();
    }

    private HttpRequest moveRequest(String gameId, String from, String to, String promotion) {
        return HttpRequest.newBuilder(URI.create(address + "/v2/games/" + gameId + "/moves?from=" + encoded(from) + "&to=" + encoded(to) + "&promotion=" + encoded(promotion)))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();
    }

    private HttpRequest materialRequest(String gameId, String color) {
        return HttpRequest.newBuilder(URI.create(address + "/v2/games/" + gameId + "/mating-material?color=" + color))
                .GET()
                .build();
    }

    private String encoded(String text) {
        return URLEncoder.encode(text, StandardCharsets.UTF_8);
    }
}
