package software.ulpgc.chess.login.architecture.model;

public record Credentials(String id, String username, String password) {
    public boolean hasUsername(String username) {
        return this.username.equalsIgnoreCase(username);
    }

    public Credentials withPassword(String password) {
        return new Credentials(id, username, password);
    }
}
