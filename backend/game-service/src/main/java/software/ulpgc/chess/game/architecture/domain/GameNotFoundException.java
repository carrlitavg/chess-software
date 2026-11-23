package software.ulpgc.chess.game.architecture.domain;

public class GameNotFoundException extends RuntimeException {
    public GameNotFoundException(String message) {
        super(message);
    }
}
