package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.ports.GameStore;

public class ViewGameUseCase {
    private final GameStore store;

    public ViewGameUseCase(GameStore store) {
        this.store = store;
    }

    public Game execute(String id) {
        return store.load(id);
    }
}
