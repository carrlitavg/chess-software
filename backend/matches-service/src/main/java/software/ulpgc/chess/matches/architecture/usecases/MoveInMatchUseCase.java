package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.domain.NotPlayerTurnException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class MoveInMatchUseCase {
    private final MatchStore store;
    private final GameClient gameClient;

    public MoveInMatchUseCase(MatchStore store, GameClient gameClient) {
        this.store = store;
        this.gameClient = gameClient;
    }

    public void execute(String matchId, String playerId, String from, String to) {
        Match match = store.load(matchId);
        check(match, playerId);
        gameClient.move(match.gameId(), from, to);
        store.save(match.nextTurn());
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
        if (!match.isTurnOf(playerId)) {
            throw new NotPlayerTurnException("Not player turn: " + playerId);
        }
    }
}
