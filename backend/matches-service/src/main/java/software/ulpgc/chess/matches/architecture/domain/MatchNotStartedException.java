package software.ulpgc.chess.matches.architecture.domain;

public class MatchNotStartedException extends RuntimeException {
    public MatchNotStartedException(String message) {
        super(message);
    }
}
