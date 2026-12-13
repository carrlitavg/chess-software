package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.Arbiter;
import software.ulpgc.chess.game.architecture.model.GameReport;
import software.ulpgc.chess.game.architecture.ports.GameStore;

public class ViewGameUseCase {
    private final GameStore store;
    private final Arbiter arbiter;

    public ViewGameUseCase(GameStore store, Arbiter arbiter) {
        this.store = store;
        this.arbiter = arbiter;
    }

    public GameReport execute(String id) {
        return arbiter.reportOf(store.load(id));
    }
}
