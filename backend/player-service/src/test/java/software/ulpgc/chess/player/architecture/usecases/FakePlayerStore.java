package software.ulpgc.chess.player.architecture.usecases;

import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.model.Player;
import software.ulpgc.chess.player.architecture.ports.PlayerStore;

import java.util.LinkedHashMap;
import java.util.Map;

public class FakePlayerStore implements PlayerStore {
    private final Map<String, Player> players = new LinkedHashMap<>();

    @Override
    public void save(Player player) {
        players.put(player.id(), player);
    }

    @Override
    public Player load(String id) {
        if (!players.containsKey(id)) {
            throw new PlayerNotFoundException("Player not found: " + id);
        }
        return players.get(id);
    }
}
