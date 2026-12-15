package software.ulpgc.chess.login.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.validation.ValidationException;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler login;
    private final Handler logout;
    private final Handler viewSession;
    private final Handler registerCredentials;
    private final Handler changePassword;
    private final Handler deleteCredentials;

    public Webservice(String host, int port, Handler login, Handler logout, Handler viewSession,
                      Handler registerCredentials, Handler changePassword, Handler deleteCredentials) {
        this.host = host;
        this.port = port;
        this.login = login;
        this.logout = logout;
        this.viewSession = viewSession;
        this.registerCredentials = registerCredentials;
        this.changePassword = changePassword;
        this.deleteCredentials = deleteCredentials;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.exception(ValidationException.class, this::badRequest);
        config.routes.post("/sessions", login);
        config.routes.delete("/sessions/{id}", logout);
        config.routes.get("/sessions/{id}", viewSession);
        config.routes.post("/credentials", registerCredentials);
        config.routes.put("/credentials/{id}/password", changePassword);
        config.routes.delete("/credentials/{id}", deleteCredentials);
    }

    private void badRequest(ValidationException exception, Context context) {
        context.status(400).result("Missing or invalid data");
    }
}
