package software.ulpgc.chess.matches.architecture.model;

import software.ulpgc.chess.clock.architecture.model.ClockMode;

public record Match(String id, String whiteId, String blackId, String gameId, ClockMode clockMode, String winnerId, String turnId) {
    public static Match open(String id, String whiteId, ClockMode clockMode) {
        return new Match(id, whiteId, null, null, clockMode, null, null);
    }

    public Match join(String blackId, String gameId) {
        return new Match(id, whiteId, blackId, gameId, clockMode, null, whiteId);
    }

    public Match leave(String playerId) {
        return new Match(id, whiteId, blackId, gameId, clockMode, opponentOf(playerId), turnId);
    }

    public Match nextTurn() {
        return new Match(id, whiteId, blackId, gameId, clockMode, winnerId, opponentOf(turnId));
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
