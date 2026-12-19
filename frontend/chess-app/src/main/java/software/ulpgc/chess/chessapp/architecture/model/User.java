package software.ulpgc.chess.chessapp.architecture.model;

public record User(String id, String username, String name, Gender gender, int age, String photo, String playerId) {
}
