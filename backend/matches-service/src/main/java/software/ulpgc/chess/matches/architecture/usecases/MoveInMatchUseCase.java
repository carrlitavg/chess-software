package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.clock.architecture.domain.ClockOperator;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.domain.NotPlayerTurnException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;
import software.ulpgc.chess.matches.architecture.ports.SessionClient;

public class MoveInMatchUseCase {
    private final MatchStore store;
    private final SessionClient sessionClient;
    private final GameClient gameClient;
    private final TimeReader timeReader;

    public MoveInMatchUseCase(MatchStore store, SessionClient sessionClient, GameClient gameClient, TimeReader timeReader) {
        this.store = store;
        this.sessionClient = sessionClient;
        this.gameClient = gameClient;
        this.timeReader = timeReader;
    }

    public void execute(String matchId, String sessionId, String from, String to, String promotion) {
        String playerId = sessionClient.playerIdOf(sessionId);
        Match match = store.load(matchId);
        check(match, playerId);
        ClockState clock = press(match);
        String status = gameClient.move(match.gameId(), from, to, promotion);
        store.save(afterMove(match.nextTurn(clock), playerId, status));
    }

    private Match afterMove(Match match, String playerId, String status) {
        if (status.equals("Checkmate")) {
            return match.finish(playerId);
        }
        if (status.equals("Stalemate")) {
            return match.finish(Match.DRAW);
        } else {
            return match;
        }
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

    private ClockState press(Match match) {
        return clockOf(match).press(match.clock());
    }

    private ClockOperator clockOf(Match match) {
        return new ClockOperator(match.clockMode(), timeReader);
    }
}
