package software.ulpgc.chess.player.architecture.usecases;

import software.ulpgc.chess.player.architecture.model.Player;
import software.ulpgc.chess.player.architecture.ports.PlayerStore;

import java.util.UUID;

public class CreatePlayerUseCase {
    private final PlayerStore store;

    public CreatePlayerUseCase(PlayerStore store) {
        this.store = store;
    }

    public String execute(String name) {
        Player player = new Player(UUID.randomUUID().toString(), name);
        store.save(player);
        return player.id();
    }
}
