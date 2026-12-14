package software.ulpgc.chess.matches.architecture.model;

import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;

import java.time.Instant;

public record Match(String id, String whiteId, String blackId, String gameId, ClockMode clockMode, ClockState clock, String winnerId, String turnId, Instant openedAt) {
    public static final String DRAW = "draw";

    public static Match open(String id, String whiteId, ClockMode clockMode, Instant openedAt) {
        return new Match(id, whiteId, null, null, clockMode, null, null, null, openedAt);
    }

    public Match join(String blackId, String gameId, ClockState clock) {
        return new Match(id, whiteId, blackId, gameId, clockMode, clock, null, whiteId, openedAt);
    }

    public Match leave(String playerId) {
        return new Match(id, whiteId, blackId, gameId, clockMode, clock, opponentOf(playerId), turnId, openedAt);
    }

    public Match nextTurn(ClockState clock) {
        return new Match(id, whiteId, blackId, gameId, clockMode, clock, winnerId, opponentOf(turnId), openedAt);
    }

    public Match timeOut() {
        return new Match(id, whiteId, blackId, gameId, clockMode, clock, opponentOf(turnId), turnId, openedAt);
    }

    public Match finish(String winnerId) {
        return new Match(id, whiteId, blackId, gameId, clockMode, clock, winnerId, turnId, openedAt);
    }

    public boolean isTurnOf(String playerId) {
        if (playerId.equals(turnId)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isWaiting() {
        if (blackId == null) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFinished() {
        if (winnerId == null) {
            return false;
        } else {
            return true;
        }
    }

    public boolean hasPlayer(String playerId) {
        if (playerId.equals(whiteId) || playerId.equals(blackId)) {
            return true;
        } else {
            return false;
        }
    }

    private String opponentOf(String playerId) {
        if (playerId.equals(whiteId)) {
            return blackId;
        } else {
            return whiteId;
        }
    }
}
