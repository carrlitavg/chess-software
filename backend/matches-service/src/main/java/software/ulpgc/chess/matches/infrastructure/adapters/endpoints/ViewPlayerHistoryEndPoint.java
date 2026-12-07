package software.ulpgc.chess.matches.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.chess.matches.architecture.usecases.ViewPlayerHistoryUseCase;

public class ViewPlayerHistoryEndPoint implements Handler {
    private final ViewPlayerHistoryUseCase useCase;
    private final Gson gson = new Gson();

    public ViewPlayerHistoryEndPoint(ViewPlayerHistoryUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.result(gson.toJson(useCase.execute(playerIdOf(context))));
    }

    private String playerIdOf(Context context) {
        return context.pathParam("id");
    }
}
