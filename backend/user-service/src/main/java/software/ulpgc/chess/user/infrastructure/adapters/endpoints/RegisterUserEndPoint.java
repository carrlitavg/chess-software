package software.ulpgc.chess.user.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.user.architecture.domain.UsernameTakenException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.usecases.RegisterUserUseCase;

public class RegisterUserEndPoint implements Handler {
    private final RegisterUserUseCase useCase;

    public RegisterUserEndPoint(RegisterUserUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(usernameOf(context), nameOf(context), genderOf(context), ageOf(context), photoOf(context), passwordOf(context)));
        } catch (UsernameTakenException e) {
            context.status(409);
            context.result(e.getMessage());
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result("Invalid gender or age");
        }
    }

    private String usernameOf(Context context) {
        return context.formParam("username");
    }

    private String nameOf(Context context) {
        return context.formParam("name");
    }

    private Gender genderOf(Context context) {
        return Gender.valueOf(context.formParam("gender"));
    }

    private int ageOf(Context context) {
        return Integer.parseInt(context.formParam("age"));
    }

    private String photoOf(Context context) {
        return context.formParam("photo");
    }

    private String passwordOf(Context context) {
        return context.formParam("password");
    }
}
