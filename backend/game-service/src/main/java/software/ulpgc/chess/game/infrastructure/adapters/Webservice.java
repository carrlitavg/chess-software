package software.ulpgc.chess.game.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler createGame;
    private final Handler viewGame;
    private final Handler movePiece;

    public Webservice(String host, int port, Handler createGame, Handler viewGame, Handler movePiece) {
        this.host = host;
        this.port = port;
        this.createGame = createGame;
        this.viewGame = viewGame;
        this.movePiece = movePiece;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/games", createGame);
        config.routes.get("/games/{id}", viewGame);
        config.routes.post("/games/{id}/moves", movePiece);
    }
}
