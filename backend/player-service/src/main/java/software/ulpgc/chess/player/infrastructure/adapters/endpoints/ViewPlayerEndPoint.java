package software.ulpgc.chess.player.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.usecases.ViewPlayerUseCase;

public class ViewPlayerEndPoint implements Handler {
    private final ViewPlayerUseCase useCase;
    private final Gson gson = new Gson();

    public ViewPlayerEndPoint(ViewPlayerUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(gson.toJson(useCase.execute(idOf(context))));
        } catch (PlayerNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
