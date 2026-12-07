package software.ulpgc.chess.matches.architecture.domain;

public class MatchFinishedException extends RuntimeException {
    public MatchFinishedException(String message) {
        super(message);
    }
}
