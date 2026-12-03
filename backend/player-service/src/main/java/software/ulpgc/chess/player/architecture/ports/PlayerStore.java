package software.ulpgc.chess.player.architecture.ports;

import software.ulpgc.chess.player.architecture.model.Player;

public interface PlayerStore {
    void save(Player player);
    Player load(String id);
}
