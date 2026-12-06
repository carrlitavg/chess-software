package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.util.UUID;

public class OpenMatchUseCase {
    private final MatchStore store;

    public OpenMatchUseCase(MatchStore store) {
        this.store = store;
    }

    public String execute(String whiteId, ClockMode clockMode) {
        Match match = Match.open(UUID.randomUUID().toString(), whiteId, clockMode);
        store.save(match);
        return match.id();
    }
}
