package software.ulpgc.chess.user.infrastructure.adapters;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.ports.CredentialsClient;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpCredentialsClient implements CredentialsClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpCredentialsClient(String address) {
        this.address = address;
    }

    @Override
    public void register(String userId, String username, String password) {
        check(send(request("POST", "/credentials", "userId=" + encoded(userId) + "&username=" + encoded(username) + "&password=" + encoded(password))));
    }

    @Override
    public void delete(String userId, String password) {
        check(send(request("DELETE", "/credentials/" + encoded(userId), "password=" + encoded(password))));
    }

    private void check(HttpResponse<String> response) {
        if (response.statusCode() == 401) {
            throw new WrongPasswordException("Wrong password");
        } else if (response.statusCode() != 200) {
            throw new IllegalStateException("Login service answered " + response.statusCode());
        }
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

    private HttpRequest request(String method, String path, String form) {
        return HttpRequest.newBuilder(URI.create(address + path))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .method(method, HttpRequest.BodyPublishers.ofString(form))
                .build();
    }

    private String encoded(String text) {
        return URLEncoder.encode(text, StandardCharsets.UTF_8);
    }
}
