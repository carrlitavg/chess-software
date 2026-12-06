package software.ulpgc.chess.matches.architecture.domain;

public class MatchNotFoundException extends RuntimeException {
    public MatchNotFoundException(String message) {
        super(message);
    }
}
