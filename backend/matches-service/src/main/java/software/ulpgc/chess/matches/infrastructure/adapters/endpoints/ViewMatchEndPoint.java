package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.usecases.ViewMatchUseCase;

public class ViewMatchEndPoint implements Handler {
    private final ViewMatchUseCase useCase;
    private final Gson gson = new Gson();

    public ViewMatchEndPoint(ViewMatchUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(gson.toJson(useCase.execute(idOf(context))));
        } catch (MatchNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
