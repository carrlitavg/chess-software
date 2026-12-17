package software.ulpgc.chess.login.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.usecases.LoginUseCase;

public class LoginEndPoint implements Handler {
    private final LoginUseCase useCase;

    public LoginEndPoint(LoginUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(usernameOf(context), passwordOf(context)));
        } catch (WrongCredentialsException e) {
            context.status(401);
            context.result(e.getMessage());
        }
    }

    private String usernameOf(Context context) {
        return context.formParamAsClass("username", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private String passwordOf(Context context) {
        return context.formParamAsClass("password", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
