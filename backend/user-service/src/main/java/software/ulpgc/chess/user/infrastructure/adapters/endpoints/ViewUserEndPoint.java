package software.ulpgc.chess.user.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.usecases.ViewUserUseCase;

public class ViewUserEndPoint implements Handler {
    private final ViewUserUseCase useCase;
    private final Gson gson = new Gson();

    public ViewUserEndPoint(ViewUserUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(jsonWithoutPassword(useCase.execute(idOf(context))));
        } catch (UserNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String jsonWithoutPassword(User user) {
        JsonObject json = gson.toJsonTree(user).getAsJsonObject();
        json.remove("password");
        return json.toString();
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
