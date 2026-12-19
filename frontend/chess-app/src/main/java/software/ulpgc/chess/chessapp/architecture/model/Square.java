package software.ulpgc.chess.chessapp.architecture.model;

public record Square(String file, String rank) {
    public String name() {
        return file.toLowerCase() + rank.substring(1);
    }
}
