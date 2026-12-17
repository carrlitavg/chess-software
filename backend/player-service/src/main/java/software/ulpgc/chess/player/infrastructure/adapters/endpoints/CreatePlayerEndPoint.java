package software.ulpgc.chess.player.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.player.architecture.usecases.CreatePlayerUseCase;

public class CreatePlayerEndPoint implements Handler {
    private final CreatePlayerUseCase useCase;

    public CreatePlayerEndPoint(CreatePlayerUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.result(useCase.execute(nameOf(context)));
    }

    private String nameOf(Context context) {
        return context.queryParamAsClass("name", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
