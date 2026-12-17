package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.domain.InvalidSessionException;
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
            context.result(useCase.execute(sessionOf(context), clockModeOf(context)));
        } catch (InvalidSessionException e) {
            context.status(401);
            context.result(e.getMessage());
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result("Invalid clock mode");
        }
    }

    private String sessionOf(Context context) {
        return context.queryParamAsClass("session", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private ClockMode clockModeOf(Context context) {
        return ClockMode.valueOf(context.queryParamAsClass("clockMode", String.class).get());
    }
}
