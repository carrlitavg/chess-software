package software.ulpgc.chess.user.architecture.model;

public record User(String id, String nickname, String name, Gender gender, int age, String photo, String password, String playerId) {
}
