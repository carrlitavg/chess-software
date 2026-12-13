package software.ulpgc.chess.login.architecture.model;

public record Session(String id, String userId, long lastAccess) {
    private static final long MAX_INACTIVITY = 90L * 24 * 60 * 60 * 1000;

    public boolean isExpiredAt(long now) {
        return now - lastAccess > MAX_INACTIVITY;
    }

    public Session touchedAt(long now) {
        return new Session(id, userId, now);
    }
}
