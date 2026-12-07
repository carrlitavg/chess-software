package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class JoinMatchUseCase {
    private final MatchStore store;
    private final GameClient gameClient;

    public JoinMatchUseCase(MatchStore store, GameClient gameClient) {
        this.store = store;
        this.gameClient = gameClient;
    }

    public String execute(String matchId, String blackId) {
        Match match = store.load(matchId);
        if (!match.isWaiting()) {
            throw new MatchFullException("Match is full: " + matchId);
        }
        Match joined = match.join(blackId, gameClient.create());
        store.save(joined);
        return joined.gameId();
    }
}
