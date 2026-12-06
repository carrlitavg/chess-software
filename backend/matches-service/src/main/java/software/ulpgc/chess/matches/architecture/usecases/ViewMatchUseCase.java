package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class ViewMatchUseCase {
    private final MatchStore store;

    public ViewMatchUseCase(MatchStore store) {
        this.store = store;
    }

    public Match execute(String id) {
        return store.load(id);
    }
}
