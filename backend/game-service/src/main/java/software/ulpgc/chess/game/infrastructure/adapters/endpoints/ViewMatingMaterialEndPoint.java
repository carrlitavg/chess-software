package software.ulpgc.chess.game.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.model.Color;
import software.ulpgc.chess.game.architecture.usecases.ViewMatingMaterialUseCase;

public class ViewMatingMaterialEndPoint implements Handler {
    private final ViewMatingMaterialUseCase useCase;

    public ViewMatingMaterialEndPoint(ViewMatingMaterialUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(String.valueOf(useCase.execute(idOf(context), colorOf(context))));
        } catch (GameNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result("Invalid color");
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private Color colorOf(Context context) {
        return Color.valueOf(context.queryParamAsClass("color", String.class).get());
    }
}
