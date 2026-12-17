package software.ulpgc.chess.login.architecture.domain;

public class CredentialsTakenException extends RuntimeException {
    public CredentialsTakenException(String message) {
        super(message);
    }
}
