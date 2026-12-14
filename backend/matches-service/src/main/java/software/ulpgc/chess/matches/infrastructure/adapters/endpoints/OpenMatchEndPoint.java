package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.usecases.OpenMatchUseCase;

public class OpenMatchEndPoint implements Handler {
    private final OpenMatchUseCase useCase;

    public OpenMatchEndPoint(OpenMatchUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(whiteIdOf(context), clockModeOf(context)));
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result("Invalid clock mode");
        }
    }

    private String whiteIdOf(Context context) {
        return context.queryParamAsClass("whiteId", String.class).get();
    }

    private ClockMode clockModeOf(Context context) {
        return ClockMode.valueOf(context.queryParamAsClass("clockMode", String.class).get());
    }
}
