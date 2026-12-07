package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.util.List;

public class ViewWaitingMatchesUseCase {
    private final MatchStore store;

    public ViewWaitingMatchesUseCase(MatchStore store) {
        this.store = store;
    }

    public List<Match> execute() {
        return store.loadAll().stream().filter(Match::isWaiting).toList();
    }
}
