package software.ulpgc.chess.login;

import software.ulpgc.chess.login.architecture.ports.CredentialsStore;
import software.ulpgc.chess.login.architecture.ports.PasswordHasher;
import software.ulpgc.chess.login.architecture.ports.SessionStore;
import software.ulpgc.chess.login.architecture.usecases.ChangePasswordUseCase;
import software.ulpgc.chess.login.architecture.usecases.DeleteCredentialsUseCase;
import software.ulpgc.chess.login.architecture.usecases.LoginUseCase;
import software.ulpgc.chess.login.architecture.usecases.LogoutUseCase;
import software.ulpgc.chess.login.architecture.usecases.RegisterCredentialsUseCase;
import software.ulpgc.chess.login.architecture.usecases.ViewSessionUseCase;
import software.ulpgc.chess.login.infrastructure.adapters.PostgresCredentialsStore;
import software.ulpgc.chess.login.infrastructure.adapters.PostgresSessionStore;
import software.ulpgc.chess.login.infrastructure.adapters.Pbkdf2PasswordHasher;
import software.ulpgc.chess.login.infrastructure.adapters.Webservice;
import software.ulpgc.chess.login.infrastructure.adapters.endpoints.ChangePasswordEndPoint;
import software.ulpgc.chess.login.infrastructure.adapters.endpoints.DeleteCredentialsEndPoint;
import software.ulpgc.chess.login.infrastructure.adapters.endpoints.LoginEndPoint;
import software.ulpgc.chess.login.infrastructure.adapters.endpoints.LogoutEndPoint;
import software.ulpgc.chess.login.infrastructure.adapters.endpoints.RegisterCredentialsEndPoint;
import software.ulpgc.chess.login.infrastructure.adapters.endpoints.ViewSessionEndPoint;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new LoginEndPoint(new LoginUseCase(credentialsStore(), sessionStore(), hasher())),
                new LogoutEndPoint(new LogoutUseCase(sessionStore())),
                new ViewSessionEndPoint(new ViewSessionUseCase(sessionStore(), credentialsStore())),
                new RegisterCredentialsEndPoint(new RegisterCredentialsUseCase(credentialsStore(), hasher())),
                new ChangePasswordEndPoint(new ChangePasswordUseCase(credentialsStore(), hasher())),
                new DeleteCredentialsEndPoint(new DeleteCredentialsUseCase(credentialsStore(), hasher()))
        ).start();
    }

    private static CredentialsStore credentialsStore() {
        return new PostgresCredentialsStore(System.getenv("DATABASE_URL"));
    }

    private static SessionStore sessionStore() {
        return new PostgresSessionStore(System.getenv("DATABASE_URL"));
    }

    private static PasswordHasher hasher() {
        return new Pbkdf2PasswordHasher();
    }
}
