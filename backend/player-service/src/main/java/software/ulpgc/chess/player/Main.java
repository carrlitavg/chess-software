package software.ulpgc.chess.player;

import software.ulpgc.chess.player.architecture.ports.PlayerStore;
import software.ulpgc.chess.player.architecture.usecases.CreatePlayerUseCase;
import software.ulpgc.chess.player.architecture.usecases.ViewPlayerUseCase;
import software.ulpgc.chess.player.infrastructure.adapters.PostgresPlayerStore;
import software.ulpgc.chess.player.infrastructure.adapters.Webservice;
import software.ulpgc.chess.player.infrastructure.adapters.endpoints.CreatePlayerEndPoint;
import software.ulpgc.chess.player.infrastructure.adapters.endpoints.ViewPlayerEndPoint;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new CreatePlayerEndPoint(new CreatePlayerUseCase(store())),
                new ViewPlayerEndPoint(new ViewPlayerUseCase(store()))
        ).start();
    }

    private static PlayerStore store() {
        return new PostgresPlayerStore(System.getenv("DATABASE_URL"));
    }
}
