package software.ulpgc.chess.matches.architecture.domain;

public class InvalidMoveException extends RuntimeException {
    public InvalidMoveException(String message) {
        super(message);
    }
}
