package software.ulpgc.chess.user;

import software.ulpgc.chess.user.architecture.ports.PasswordHasher;
import software.ulpgc.chess.user.architecture.ports.PlayerClient;
import software.ulpgc.chess.user.architecture.ports.SessionClient;
import software.ulpgc.chess.user.architecture.ports.UserStore;
import software.ulpgc.chess.user.architecture.usecases.ChangePasswordUseCase;
import software.ulpgc.chess.user.architecture.usecases.RegisterUserUseCase;
import software.ulpgc.chess.user.architecture.usecases.UnregisterUserUseCase;
import software.ulpgc.chess.user.architecture.usecases.UpdateProfileUseCase;
import software.ulpgc.chess.user.architecture.usecases.ViewUserUseCase;
import software.ulpgc.chess.user.infrastructure.adapters.SqliteUserStore;
import software.ulpgc.chess.user.infrastructure.adapters.HttpPlayerClient;
import software.ulpgc.chess.user.infrastructure.adapters.HttpSessionClient;
import software.ulpgc.chess.user.infrastructure.adapters.Pbkdf2PasswordHasher;
import software.ulpgc.chess.user.infrastructure.adapters.Webservice;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.ChangePasswordEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.RegisterUserEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.UnregisterUserEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.UpdateProfileEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.ViewUserEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new RegisterUserEndPoint(new RegisterUserUseCase(store(), playerClient(args[2]), hasher())),
                new ViewUserEndPoint(new ViewUserUseCase(store())),
                new UnregisterUserEndPoint(new UnregisterUserUseCase(store(), hasher())),
                new ChangePasswordEndPoint(new ChangePasswordUseCase(store(), hasher())),
                new UpdateProfileEndPoint(new UpdateProfileUseCase(store(), sessionClient(args[3])))
        ).start();
    }

    private static UserStore store() {
        return new SqliteUserStore(Path.of("user.db"));
    }

    private static PlayerClient playerClient(String address) {
        return new HttpPlayerClient(address);
    }

    private static PasswordHasher hasher() {
        return new Pbkdf2PasswordHasher();
    }

    private static SessionClient sessionClient(String address) {
        return new HttpSessionClient(address);
    }
}
