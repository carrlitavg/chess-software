package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.Referee;
import software.ulpgc.chess.game.architecture.model.GameReport;
import software.ulpgc.chess.game.architecture.ports.GameStore;

public class ViewGameUseCase {
    private final GameStore store;
    private final Referee referee;

    public ViewGameUseCase(GameStore store, Referee referee) {
        this.store = store;
        this.referee = referee;
    }

    public GameReport execute(String id) {
        return referee.reportOf(store.load(id));
    }
}
