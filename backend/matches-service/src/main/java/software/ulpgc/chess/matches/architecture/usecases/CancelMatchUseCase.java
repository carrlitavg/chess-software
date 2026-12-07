package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class CancelMatchUseCase {
    private final MatchStore store;

    public CancelMatchUseCase(MatchStore store) {
        this.store = store;
    }

    public void execute(String matchId, String playerId) {
        Match match = store.load(matchId);
        check(match, playerId);
        store.delete(matchId);
    }

    private void check(Match match, String playerId) {
        if (!match.hasPlayer(playerId)) {
            throw new NotMatchPlayerException("Player not in match: " + playerId);
        }
        if (!match.isWaiting()) {
            throw new MatchFullException("Match is full: " + match.id());
        }
    }
}
