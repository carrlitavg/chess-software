package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;
import software.ulpgc.chess.matches.architecture.ports.SessionClient;

import java.util.UUID;

public class OpenMatchUseCase {
    private final MatchStore store;
    private final SessionClient sessionClient;
    private final TimeReader timeReader;

    public OpenMatchUseCase(MatchStore store, SessionClient sessionClient, TimeReader timeReader) {
        this.store = store;
        this.sessionClient = sessionClient;
        this.timeReader = timeReader;
    }

    public String execute(String sessionId, ClockMode clockMode) {
        Match match = Match.open(UUID.randomUUID().toString(), sessionClient.playerIdOf(sessionId), clockMode, timeReader.now());
        store.save(match);
        return match.id();
    }
}
