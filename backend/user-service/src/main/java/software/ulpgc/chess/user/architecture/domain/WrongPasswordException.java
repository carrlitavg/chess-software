package software.ulpgc.chess.user.architecture.domain;

public class WrongPasswordException extends RuntimeException {
    public WrongPasswordException(String message) {
        super(message);
    }
}
