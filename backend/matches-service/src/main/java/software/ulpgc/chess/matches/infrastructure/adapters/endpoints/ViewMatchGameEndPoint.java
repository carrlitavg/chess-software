package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.usecases.ViewMatchGameUseCase;

public class ViewMatchGameEndPoint implements Handler {
    private final ViewMatchGameUseCase useCase;

    public ViewMatchGameEndPoint(ViewMatchGameUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(idOf(context)));
        } catch (MatchNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (MatchNotStartedException e) {
            context.status(409);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
