package software.ulpgc.chess.user.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.usecases.UnregisterUserUseCase;

public class UnregisterUserEndPoint implements Handler {
    private final UnregisterUserUseCase useCase;

    public UnregisterUserEndPoint(UnregisterUserUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), passwordOf(context));
        } catch (UserNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (WrongPasswordException e) {
            context.status(403);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String passwordOf(Context context) {
        return context.formParamAsClass("password", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
