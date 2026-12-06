package software.ulpgc.chess.matches.infrastructure.adapters;

import software.ulpgc.chess.matches.architecture.ports.GameCreator;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpGameCreator implements GameCreator {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpGameCreator(String address) {
        this.address = address;
    }

    @Override
    public String create() {
        try {
            return client.send(request(), HttpResponse.BodyHandlers.ofString()).body();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private HttpRequest request() {
        return HttpRequest.newBuilder(URI.create(address + "/games"))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();
    }
}
