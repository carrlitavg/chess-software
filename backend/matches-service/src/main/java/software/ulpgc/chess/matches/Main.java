package software.ulpgc.chess.matches;

import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.clock.infrastructure.adapters.SystemTimeReader;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;
import software.ulpgc.chess.matches.architecture.usecases.*;
import software.ulpgc.chess.matches.infrastructure.adapters.SqliteMatchStore;
import software.ulpgc.chess.matches.infrastructure.adapters.HttpGameClient;
import software.ulpgc.chess.matches.infrastructure.adapters.Webservice;
import software.ulpgc.chess.matches.infrastructure.adapters.endpoints.*;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new OpenMatchEndPoint(new OpenMatchUseCase(store(), timeReader())),
                new ViewWaitingMatchesEndPoint(new ViewWaitingMatchesUseCase(store())),
                new ViewMatchEndPoint(new ViewMatchUseCase(store())),
                new JoinMatchEndPoint(new JoinMatchUseCase(store(), gameClient(args[2]), timeReader())),
                new MoveInMatchEndPoint(new MoveInMatchUseCase(store(), gameClient(args[2]), timeReader())),
                new LeaveMatchEndPoint(new LeaveMatchUseCase(store())),
                new CancelMatchEndPoint(new CancelMatchUseCase(store())),
                new ViewPlayerHistoryEndPoint(new ViewPlayerHistoryUseCase(store()))
        ).start();
    }

    private static MatchStore store() {
        return new SqliteMatchStore(Path.of("matches.db"));
    }

    private static GameClient gameClient(String address) {
        return new HttpGameClient(address);
    }

    private static TimeReader timeReader() {
        return new SystemTimeReader();
    }
}
