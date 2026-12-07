package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.util.List;

public class ViewPlayerHistoryUseCase {
    private final MatchStore store;

    public ViewPlayerHistoryUseCase(MatchStore store) {
        this.store = store;
    }

    public List<Match> execute(String playerId) {
        return store.loadAll().stream()
                .filter(match -> match.hasPlayer(playerId))
                .filter(match -> !match.isWaiting())
                .toList();
    }
}
