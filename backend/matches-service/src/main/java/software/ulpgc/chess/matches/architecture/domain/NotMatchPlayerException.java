package software.ulpgc.chess.matches.architecture.domain;

public class NotMatchPlayerException extends RuntimeException {
    public NotMatchPlayerException(String message) {
        super(message);
    }
}
