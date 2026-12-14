package software.ulpgc.chess.game.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.domain.InvalidMoveException;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.model.Promotion;
import software.ulpgc.chess.game.architecture.model.Square;
import software.ulpgc.chess.game.architecture.usecases.MovePieceUseCase;

import static software.ulpgc.chess.game.architecture.model.Square.at;

public class MovePieceEndPoint implements Handler {
    private final MovePieceUseCase useCase;
    private final Gson gson = new Gson();

    public MovePieceEndPoint(MovePieceUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(gson.toJson(useCase.execute(idOf(context), moveOf(context))));
        } catch (GameNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (InvalidMoveException | Square.ParseException | IllegalArgumentException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private Move moveOf(Context context) {
        return new Move(at(context.queryParamAsClass("from", String.class).get()), at(context.queryParamAsClass("to", String.class).get()), promotionOf(context));
    }

    private Promotion promotionOf(Context context) {
        if (context.queryParam("promotion") == null) {
            return Promotion.Queen;
        } else {
            return Promotion.valueOf(context.queryParam("promotion"));
        }
    }
}
