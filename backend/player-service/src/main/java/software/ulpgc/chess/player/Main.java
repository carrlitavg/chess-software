package software.ulpgc.chess.player;

import software.ulpgc.chess.player.architecture.ports.PlayerStore;
import software.ulpgc.chess.player.architecture.usecases.CreatePlayerUseCase;
import software.ulpgc.chess.player.architecture.usecases.ViewPlayerUseCase;
import software.ulpgc.chess.player.infrastructure.adapters.SqlitePlayerStore;
import software.ulpgc.chess.player.infrastructure.adapters.Webservice;
import software.ulpgc.chess.player.infrastructure.adapters.endpoints.CreatePlayerEndPoint;
import software.ulpgc.chess.player.infrastructure.adapters.endpoints.ViewPlayerEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new CreatePlayerEndPoint(new CreatePlayerUseCase(store())),
                new ViewPlayerEndPoint(new ViewPlayerUseCase(store()))
        ).start();
    }

    private static PlayerStore store() {
        return new SqlitePlayerStore(Path.of("player.db"));
    }
}
