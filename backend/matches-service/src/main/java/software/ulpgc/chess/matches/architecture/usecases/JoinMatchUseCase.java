package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameCreator;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class JoinMatchUseCase {
    private final MatchStore store;
    private final GameCreator gameCreator;

    public JoinMatchUseCase(MatchStore store, GameCreator gameCreator) {
        this.store = store;
        this.gameCreator = gameCreator;
    }

    public String execute(String matchId, String blackId) {
        Match match = store.load(matchId);
        if (!match.isWaiting()) {
            throw new MatchFullException("Match is full: " + matchId);
        }
        Match joined = match.join(blackId, gameCreator.create());
        store.save(joined);
        return joined.gameId();
    }
}
