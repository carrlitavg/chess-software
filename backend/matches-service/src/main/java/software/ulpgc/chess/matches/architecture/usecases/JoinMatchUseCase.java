package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.clock.architecture.domain.ClockOperator;
import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.matches.architecture.domain.AlreadyInMatchException;
import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class JoinMatchUseCase {
    private final MatchStore store;
    private final GameClient gameClient;
    private final TimeReader timeReader;

    public JoinMatchUseCase(MatchStore store, GameClient gameClient, TimeReader timeReader) {
        this.store = store;
        this.gameClient = gameClient;
        this.timeReader = timeReader;
    }

    public String execute(String matchId, String blackId) {
        Match match = store.load(matchId);
        check(match, blackId);
        Match joined = match.join(blackId, gameClient.create(), clockOf(match).start());
        store.save(joined);
        return joined.gameId();
    }

    private void check(Match match, String blackId) {
        if (!match.isWaiting()) {
            throw new MatchFullException("Match is full: " + match.id());
        }
        if (match.hasPlayer(blackId)) {
            throw new AlreadyInMatchException("Player already in match: " + blackId);
        }
    }

    private ClockOperator clockOf(Match match) {
        return new ClockOperator(match.clockMode(), timeReader);
    }
}
