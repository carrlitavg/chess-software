package software.ulpgc.chess.login.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.usecases.ViewSessionUseCase;

public class ViewSessionEndPoint implements Handler {
    private final ViewSessionUseCase useCase;

    public ViewSessionEndPoint(ViewSessionUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(idOf(context)));
        } catch (SessionNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
