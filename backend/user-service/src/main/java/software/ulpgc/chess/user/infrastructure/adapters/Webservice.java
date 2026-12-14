package software.ulpgc.chess.user.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.validation.ValidationException;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler registerUser;
    private final Handler viewUser;
    private final Handler unregisterUser;
    private final Handler changePassword;
    private final Handler updateProfile;

    public Webservice(String host, int port, Handler registerUser, Handler viewUser, Handler unregisterUser, Handler changePassword, Handler updateProfile) {
        this.host = host;
        this.port = port;
        this.registerUser = registerUser;
        this.viewUser = viewUser;
        this.unregisterUser = unregisterUser;
        this.changePassword = changePassword;
        this.updateProfile = updateProfile;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.exception(ValidationException.class, this::badRequest);
        config.routes.post("/users", registerUser);
        config.routes.get("/users/{id}", viewUser);
        config.routes.delete("/users/{id}", unregisterUser);
        config.routes.put("/users/{id}/password", changePassword);
        config.routes.put("/users/{id}", updateProfile);
    }

    private void badRequest(ValidationException exception, Context context) {
        context.status(400).result("Missing or invalid data");
    }
}
