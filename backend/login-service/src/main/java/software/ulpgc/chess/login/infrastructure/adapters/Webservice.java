package software.ulpgc.chess.login.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler login;
    private final Handler logout;
    private final Handler viewSession;

    public Webservice(String host, int port, Handler login, Handler logout, Handler viewSession) {
        this.host = host;
        this.port = port;
        this.login = login;
        this.logout = logout;
        this.viewSession = viewSession;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/sessions", login);
        config.routes.delete("/sessions/{id}", logout);
        config.routes.get("/sessions/{id}", viewSession);
    }
}
