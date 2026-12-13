package software.ulpgc.chess.game.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.usecases.ViewGameUseCase;

public class ViewGameV1EndPoint implements Handler {
    private final ViewGameUseCase useCase;
    private final Gson gson = new Gson();

    public ViewGameV1EndPoint(ViewGameUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(gson.toJson(new Game(useCase.execute(idOf(context)).moves())));
        } catch (GameNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
