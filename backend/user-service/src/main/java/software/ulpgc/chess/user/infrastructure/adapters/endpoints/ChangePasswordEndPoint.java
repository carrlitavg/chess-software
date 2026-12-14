package software.ulpgc.chess.user.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.usecases.ChangePasswordUseCase;

public class ChangePasswordEndPoint implements Handler {
    private final ChangePasswordUseCase useCase;

    public ChangePasswordEndPoint(ChangePasswordUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), oldPasswordOf(context), newPasswordOf(context));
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

    private String oldPasswordOf(Context context) {
        return context.formParamAsClass("oldPassword", String.class).get();
    }

    private String newPasswordOf(Context context) {
        return context.formParamAsClass("newPassword", String.class).get();
    }
}
