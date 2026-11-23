package software.ulpgc.chess.game.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.game.architecture.usecases.CreateGameUseCase;

public class CreateGameEndPoint implements Handler {
    private final CreateGameUseCase useCase;

    public CreateGameEndPoint(CreateGameUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.result(useCase.execute());
    }
}
