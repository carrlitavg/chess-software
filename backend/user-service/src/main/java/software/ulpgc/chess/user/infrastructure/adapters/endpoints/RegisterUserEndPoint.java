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
        return context.formParamAsClass("username", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private String nameOf(Context context) {
        return context.formParamAsClass("name", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }

    private Gender genderOf(Context context) {
        return Gender.valueOf(context.formParamAsClass("gender", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get());
    }

    private int ageOf(Context context) {
        return context.formParamAsClass("age", Integer.class).check(age -> age != null && age >= 0, "Negative age").get();
    }

    private String photoOf(Context context) {
        return context.formParam("photo");
    }

    private String passwordOf(Context context) {
        return context.formParamAsClass("password", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
