package software.ulpgc.chess.matches.architecture.domain;

public class InvalidSessionException extends RuntimeException {
    public InvalidSessionException(String message) {
        super(message);
    }
}
