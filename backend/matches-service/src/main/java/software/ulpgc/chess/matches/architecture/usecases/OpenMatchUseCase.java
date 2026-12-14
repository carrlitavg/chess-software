package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.util.UUID;

public class OpenMatchUseCase {
    private final MatchStore store;
    private final TimeReader timeReader;

    public OpenMatchUseCase(MatchStore store, TimeReader timeReader) {
        this.store = store;
        this.timeReader = timeReader;
    }

    public String execute(String whiteId, ClockMode clockMode) {
        Match match = Match.open(UUID.randomUUID().toString(), whiteId, clockMode, timeReader.now());
        store.save(match);
        return match.id();
    }
}
