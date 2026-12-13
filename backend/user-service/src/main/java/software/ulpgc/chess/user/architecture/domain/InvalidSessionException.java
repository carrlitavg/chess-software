package software.ulpgc.chess.user.architecture.domain;

public class InvalidSessionException extends RuntimeException {
    public InvalidSessionException(String message) {
        super(message);
    }
}
