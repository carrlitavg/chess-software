package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.usecases.LeaveMatchUseCase;

public class LeaveMatchEndPoint implements Handler {
    private final LeaveMatchUseCase useCase;

    public LeaveMatchEndPoint(LeaveMatchUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context), sessionOf(context));
        } catch (InvalidSessionException e) {
            context.status(401);
            context.result(e.getMessage());
        } catch (MatchNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (NotMatchPlayerException e) {
            context.status(403);
            context.result(e.getMessage());
        } catch (MatchNotStartedException | MatchFinishedException e) {
            context.status(409);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String sessionOf(Context context) {
        return context.queryParamAsClass("session", String.class).check(text -> text != null && !text.isBlank(), "Empty value").get();
    }
}
