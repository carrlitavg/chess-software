package software.ulpgc.chess.chessapp.architecture.model;

import java.time.Instant;

public record Match(String id, String whiteId, String blackId, String gameId, String clockMode, Clock clock, String winnerId, String turnId, Instant openedAt) {
    public static final String DRAW = "draw";

    public boolean isWaiting() {
        return blackId == null;
    }

    public boolean isOver() {
        return winnerId != null;
    }

    public boolean isTurnOf(String playerId) {
        return playerId.equals(turnId);
    }

    public boolean isWhite(String playerId) {
        return playerId.equals(whiteId);
    }
}
