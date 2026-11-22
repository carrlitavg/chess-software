package software.ulpgc.chess.game.architecture.domain;

public class InvalidMoveException extends RuntimeException {
    public InvalidMoveException(String message) {
        super(message);
    }
}
