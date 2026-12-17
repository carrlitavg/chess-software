package software.ulpgc.chess.login.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.usecases.ChangePasswordUseCase;

public class ChangePasswordEndPoint implements Handler {
    private final ChangePasswordUseCase useCase;

    public ChangePasswordEndPoint(ChangePasswordUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), oldPasswordOf(context), newPasswordOf(context));
        } catch (CredentialsNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (WrongCredentialsException e) {
            context.status(401);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String oldPasswordOf(Context context) {
        return context.formParamAsClass("oldPassword", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private String newPasswordOf(Context context) {
        return context.formParamAsClass("newPassword", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
