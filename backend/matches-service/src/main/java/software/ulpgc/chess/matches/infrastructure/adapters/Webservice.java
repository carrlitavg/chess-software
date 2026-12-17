package software.ulpgc.chess.matches.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.validation.ValidationException;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler openMatch;
    private final Handler viewWaitingMatches;
    private final Handler viewMatch;
    private final Handler viewMatchGame;
    private final Handler joinMatch;
    private final Handler moveInMatch;
    private final Handler leaveMatch;
    private final Handler cancelMatch;
    private final Handler viewPlayerHistory;

    public Webservice(String host, int port, Handler openMatch, Handler viewWaitingMatches, Handler viewMatch, Handler viewMatchGame,
                      Handler joinMatch, Handler moveInMatch, Handler leaveMatch, Handler cancelMatch,
                      Handler viewPlayerHistory) {
        this.host = host;
        this.port = port;
        this.openMatch = openMatch;
        this.viewWaitingMatches = viewWaitingMatches;
        this.viewMatch = viewMatch;
        this.viewMatchGame = viewMatchGame;
        this.joinMatch = joinMatch;
        this.moveInMatch = moveInMatch;
        this.leaveMatch = leaveMatch;
        this.cancelMatch = cancelMatch;
        this.viewPlayerHistory = viewPlayerHistory;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.exception(ValidationException.class, this::badRequest);
        config.routes.post("/matches", openMatch);
        config.routes.get("/matches", viewWaitingMatches);
        config.routes.get("/matches/{id}", viewMatch);
        config.routes.get("/matches/{id}/game", viewMatchGame);
        config.routes.post("/matches/{id}/join", joinMatch);
        config.routes.post("/matches/{id}/moves", moveInMatch);
        config.routes.post("/matches/{id}/leave", leaveMatch);
        config.routes.delete("/matches/{id}", cancelMatch);
        config.routes.get("/players/{id}/history", viewPlayerHistory);
    }

    private void badRequest(ValidationException exception, Context context) {
        context.status(400).result("Missing or invalid data");
    }
}
