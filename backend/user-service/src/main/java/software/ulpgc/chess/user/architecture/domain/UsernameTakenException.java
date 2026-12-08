package software.ulpgc.chess.user.architecture.domain;

public class UsernameTakenException extends RuntimeException {
    public UsernameTakenException(String message) {
        super(message);
    }
}
