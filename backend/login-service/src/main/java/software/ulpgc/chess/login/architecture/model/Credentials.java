package software.ulpgc.chess.login.architecture.model;

public record Credentials(String id, String username, String password) {
    public boolean hasUsername(String username) {
        return this.username.equalsIgnoreCase(username);
    }

    public boolean hasPassword(String password) {
        return this.password.equals(password);
    }
}
