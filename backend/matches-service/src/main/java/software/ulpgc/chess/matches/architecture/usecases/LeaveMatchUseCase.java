package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class LeaveMatchUseCase {
    private final MatchStore store;

    public LeaveMatchUseCase(MatchStore store) {
        this.store = store;
    }

    public void execute(String matchId, String playerId) {
        Match match = store.load(matchId);
        check(match, playerId);
        store.save(match.leave(playerId));
    }

    private void check(Match match, String playerId) {
        if (!match.hasPlayer(playerId)) {
            throw new NotMatchPlayerException("Player not in match: " + playerId);
        }
        if (match.isWaiting()) {
            throw new MatchNotStartedException("Match not started: " + match.id());
        }
        if (match.isFinished()) {
            throw new MatchFinishedException("Match is finished: " + match.id());
        }
    }
}
