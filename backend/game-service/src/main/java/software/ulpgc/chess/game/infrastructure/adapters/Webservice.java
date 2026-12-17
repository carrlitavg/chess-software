package software.ulpgc.chess.game.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.validation.ValidationException;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler createGame;
    private final Handler viewGameV1;
    private final Handler movePieceV1;
    private final Handler viewGame;
    private final Handler movePiece;
    private final Handler checkMatingMaterial;

    public Webservice(String host, int port, Handler createGame, Handler viewGameV1, Handler movePieceV1, Handler viewGame, Handler movePiece, Handler checkMatingMaterial) {
        this.host = host;
        this.port = port;
        this.createGame = createGame;
        this.viewGameV1 = viewGameV1;
        this.movePieceV1 = movePieceV1;
        this.viewGame = viewGame;
        this.movePiece = movePiece;
        this.checkMatingMaterial = checkMatingMaterial;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.exception(ValidationException.class, this::badRequest);
        config.routes.post("/v1/games", createGame);
        config.routes.get("/v1/games/{id}", viewGameV1);
        config.routes.post("/v1/games/{id}/moves", movePieceV1);
        config.routes.post("/v2/games", createGame);
        config.routes.get("/v2/games/{id}", viewGame);
        config.routes.post("/v2/games/{id}/moves", movePiece);
        config.routes.get("/v2/games/{id}/mating-material", checkMatingMaterial);
    }

    private void badRequest(ValidationException exception, Context context) {
        context.status(400).result("Missing or invalid data");
    }
}
