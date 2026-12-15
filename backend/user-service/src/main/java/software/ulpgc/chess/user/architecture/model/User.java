package software.ulpgc.chess.user.architecture.model;

public record User(String id, String username, String name, Gender gender, int age, String photo, String playerId) {
    public boolean hasUsername(String username) {
        return this.username.equalsIgnoreCase(username);
    }

    public User withProfile(String name, Gender gender, int age, String photo) {
        return new User(id, username, name, gender, age, photo, playerId);
    }
}
