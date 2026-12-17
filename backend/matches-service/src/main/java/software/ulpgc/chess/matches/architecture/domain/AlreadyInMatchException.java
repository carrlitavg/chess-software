package software.ulpgc.chess.matches.architecture.domain;

public class AlreadyInMatchException extends RuntimeException {
    public AlreadyInMatchException(String message) {
        super(message);
    }
}
