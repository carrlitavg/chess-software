package software.ulpgc.chess.player.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.validation.ValidationException;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler createPlayer;
    private final Handler viewPlayer;

    public Webservice(String host, int port, Handler createPlayer, Handler viewPlayer) {
        this.host = host;
        this.port = port;
        this.createPlayer = createPlayer;
        this.viewPlayer = viewPlayer;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.exception(ValidationException.class, this::badRequest);
        config.routes.post("/players", createPlayer);
        config.routes.get("/players/{id}", viewPlayer);
    }

    private void badRequest(ValidationException exception, Context context) {
        context.status(400).result("Missing or invalid data");
    }
}
