package software.ulpgc.chess.user.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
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
            useCase.execute(idOf(context), passwordOf(context), nameOf(context), genderOf(context), ageOf(context), photoOf(context));
        } catch (UserNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (WrongPasswordException e) {
            context.status(403);
            context.result(e.getMessage());
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result("Invalid gender or age");
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String passwordOf(Context context) {
        return context.formParam("password");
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
}
