package software.ulpgc.chess.matches.architecture.model;

import software.ulpgc.chess.clock.architecture.model.ClockMode;

public record Match(String id, String whiteId, String blackId, String gameId, ClockMode mode) {
    public static Match open(String id, String whiteId, ClockMode mode) {
        return new Match(id, whiteId, null, null, mode);
    }

    public Match join(String blackId, String gameId) {
        return new Match(id, whiteId, blackId, gameId, mode);
    }

    public boolean isWaiting() {
        if (blackId == null) {
            return true;
        } else {
            return false;
        }
    }
}
