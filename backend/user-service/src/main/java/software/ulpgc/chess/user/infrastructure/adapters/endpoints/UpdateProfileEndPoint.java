package software.ulpgc.chess.user.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.user.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.usecases.UpdateProfileUseCase;

public class UpdateProfileEndPoint implements Handler {
    private final UpdateProfileUseCase useCase;

    public UpdateProfileEndPoint(UpdateProfileUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), sessionOf(context), nameOf(context), genderOf(context), ageOf(context), photoOf(context));
        } catch (UserNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (InvalidSessionException e) {
            context.status(401);
            context.result(e.getMessage());
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result("Invalid gender or age");
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String sessionOf(Context context) {
        return context.formParamAsClass("session", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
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
}
