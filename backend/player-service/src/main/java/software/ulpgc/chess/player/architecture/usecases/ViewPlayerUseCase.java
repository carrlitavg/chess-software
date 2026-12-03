package software.ulpgc.chess.player.architecture.usecases;

import software.ulpgc.chess.player.architecture.model.Player;
import software.ulpgc.chess.player.architecture.ports.PlayerStore;

public class ViewPlayerUseCase {
    private final PlayerStore store;

    public ViewPlayerUseCase(PlayerStore store) {
        this.store = store;
    }

    public Player execute(String id) {
        return store.load(id);
    }
}
