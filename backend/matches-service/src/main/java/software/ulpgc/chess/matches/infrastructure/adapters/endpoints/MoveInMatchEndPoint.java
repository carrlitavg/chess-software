package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.clock.architecture.domain.TimeOutException;
import software.ulpgc.chess.matches.architecture.domain.*;
import software.ulpgc.chess.matches.architecture.usecases.MoveInMatchUseCase;

public class MoveInMatchEndPoint implements Handler {
    private final MoveInMatchUseCase useCase;

    public MoveInMatchEndPoint(MoveInMatchUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), playerIdOf(context), fromOf(context), toOf(context));
        } catch (MatchNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (NotMatchPlayerException e) {
            context.status(403);
            context.result(e.getMessage());
        } catch (MatchNotStartedException | MatchFinishedException | NotPlayerTurnException | TimeOutException e) {
            context.status(409);
            context.result(e.getMessage());
        } catch (InvalidMoveException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String playerIdOf(Context context) {
        return context.queryParamAsClass("playerId", String.class).get();
    }

    private String fromOf(Context context) {
        return context.queryParamAsClass("from", String.class).get();
    }

    private String toOf(Context context) {
        return context.queryParamAsClass("to", String.class).get();
    }
}
