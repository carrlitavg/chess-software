package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.matches.architecture.domain.AlreadyInMatchException;
import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.usecases.JoinMatchUseCase;

public class JoinMatchEndPoint implements Handler {
    private final JoinMatchUseCase useCase;

    public JoinMatchEndPoint(JoinMatchUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(idOf(context), sessionOf(context)));
        } catch (InvalidSessionException e) {
            context.status(401);
            context.result(e.getMessage());
        } catch (MatchNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (MatchFullException | AlreadyInMatchException e) {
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
