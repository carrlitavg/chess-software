package software.ulpgc.chess.login.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.usecases.DeleteCredentialsUseCase;

public class DeleteCredentialsEndPoint implements Handler {
    private final DeleteCredentialsUseCase useCase;

    public DeleteCredentialsEndPoint(DeleteCredentialsUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), passwordOf(context));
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

    private String passwordOf(Context context) {
        return context.formParamAsClass("password", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
