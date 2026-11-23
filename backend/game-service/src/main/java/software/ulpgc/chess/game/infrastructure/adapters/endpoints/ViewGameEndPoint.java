package software.ulpgc.chess.game.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.usecases.ViewGameUseCase;

public class ViewGameEndPoint implements Handler {
    private final ViewGameUseCase useCase;
    private final Gson gson = new Gson();

    public ViewGameEndPoint(ViewGameUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        String id = context.pathParam("id");
        try {
            context.result(gson.toJson(useCase.execute(id)));
        } catch (GameNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }
}
