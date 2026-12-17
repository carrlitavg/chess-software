package software.ulpgc.chess.login.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.login.architecture.domain.CredentialsTakenException;
import software.ulpgc.chess.login.architecture.usecases.RegisterCredentialsUseCase;

public class RegisterCredentialsEndPoint implements Handler {
    private final RegisterCredentialsUseCase useCase;

    public RegisterCredentialsEndPoint(RegisterCredentialsUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(userIdOf(context), usernameOf(context), passwordOf(context));
        } catch (CredentialsTakenException e) {
            context.status(409);
            context.result(e.getMessage());
        }
    }

    private String userIdOf(Context context) {
        return context.formParamAsClass("userId", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private String usernameOf(Context context) {
        return context.formParamAsClass("username", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private String passwordOf(Context context) {
        return context.formParamAsClass("password", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
