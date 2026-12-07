package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.usecases.ViewWaitingMatchesUseCase;

public class ViewWaitingMatchesEndPoint implements Handler {
    private final ViewWaitingMatchesUseCase useCase;
    private final Gson gson = new Gson();

    public ViewWaitingMatchesEndPoint(ViewWaitingMatchesUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.result(gson.toJson(useCase.execute()));
    }
}
