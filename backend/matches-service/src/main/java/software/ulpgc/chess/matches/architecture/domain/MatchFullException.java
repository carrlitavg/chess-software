package software.ulpgc.chess.matches.architecture.domain;

public class MatchFullException extends RuntimeException {
    public MatchFullException(String message) {
        super(message);
    }
}
