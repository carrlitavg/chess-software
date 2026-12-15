package software.ulpgc.chess.user;

import software.ulpgc.chess.user.architecture.ports.CredentialsClient;
import software.ulpgc.chess.user.architecture.ports.PlayerClient;
import software.ulpgc.chess.user.architecture.ports.SessionClient;
import software.ulpgc.chess.user.architecture.ports.UserStore;
import software.ulpgc.chess.user.architecture.usecases.RegisterUserUseCase;
import software.ulpgc.chess.user.architecture.usecases.UnregisterUserUseCase;
import software.ulpgc.chess.user.architecture.usecases.UpdateProfileUseCase;
import software.ulpgc.chess.user.architecture.usecases.ViewUserUseCase;
import software.ulpgc.chess.user.infrastructure.adapters.SqliteUserStore;
import software.ulpgc.chess.user.infrastructure.adapters.HttpCredentialsClient;
import software.ulpgc.chess.user.infrastructure.adapters.HttpPlayerClient;
import software.ulpgc.chess.user.infrastructure.adapters.HttpSessionClient;
import software.ulpgc.chess.user.infrastructure.adapters.Webservice;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.RegisterUserEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.UnregisterUserEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.UpdateProfileEndPoint;
import software.ulpgc.chess.user.infrastructure.adapters.endpoints.ViewUserEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new RegisterUserEndPoint(new RegisterUserUseCase(store(), playerClient(args[2]), credentialsClient(args[3]))),
                new ViewUserEndPoint(new ViewUserUseCase(store())),
                new UnregisterUserEndPoint(new UnregisterUserUseCase(store(), credentialsClient(args[3]))),
                new UpdateProfileEndPoint(new UpdateProfileUseCase(store(), sessionClient(args[3])))
        ).start();
    }

    private static UserStore store() {
        return new SqliteUserStore(Path.of("user.db"));
    }

    private static PlayerClient playerClient(String address) {
        return new HttpPlayerClient(address);
    }

    private static CredentialsClient credentialsClient(String address) {
        return new HttpCredentialsClient(address);
    }

    private static SessionClient sessionClient(String address) {
        return new HttpSessionClient(address);
    }
}
