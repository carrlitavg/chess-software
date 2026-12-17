package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.ports.GameStore;

import java.util.LinkedHashMap;
import java.util.Map;

public class FakeGameStore implements GameStore {
    private final Map<String, Game> games = new LinkedHashMap<>();

    @Override
    public void save(String id, Game game) {
        games.put(id, game);
    }

    @Override
    public Game load(String id) {
        if (!games.containsKey(id)) {
            throw new GameNotFoundException("Game not found: " + id);
        }
        return games.get(id);
    }
}
