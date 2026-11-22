package software.ulpgc.chess.game.architecture.ports;

import software.ulpgc.chess.game.architecture.model.Game;

public interface GameStore {
    void save(String id, Game game);
    Game load(String id);
}
