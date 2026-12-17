package software.ulpgc.chess.matches;

import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.clock.infrastructure.adapters.SystemTimeReader;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;
import software.ulpgc.chess.matches.architecture.usecases.*;
import software.ulpgc.chess.matches.infrastructure.adapters.PostgresMatchStore;
import software.ulpgc.chess.matches.infrastructure.adapters.FlagFallWatcher;
import software.ulpgc.chess.matches.infrastructure.adapters.HttpGameClient;
import software.ulpgc.chess.matches.infrastructure.adapters.Webservice;
import software.ulpgc.chess.matches.infrastructure.adapters.endpoints.*;

public class Main {
    static void main(String[] args) {
        new FlagFallWatcher(new CloseTimedOutMatchesUseCase(store(), gameClient(args[2]), timeReader())).start();
        new Webservice(args[0], Integer.parseInt(args[1]),
                new OpenMatchEndPoint(new OpenMatchUseCase(store(), timeReader())),
                new ViewWaitingMatchesEndPoint(new ViewWaitingMatchesUseCase(store())),
                new ViewMatchEndPoint(new ViewMatchUseCase(store())),
                new ViewMatchGameEndPoint(new ViewMatchGameUseCase(store(), gameClient(args[2]))),
                new JoinMatchEndPoint(new JoinMatchUseCase(store(), gameClient(args[2]), timeReader())),
                new MoveInMatchEndPoint(new MoveInMatchUseCase(store(), gameClient(args[2]), timeReader())),
                new LeaveMatchEndPoint(new LeaveMatchUseCase(store())),
                new CancelMatchEndPoint(new CancelMatchUseCase(store())),
                new ViewPlayerHistoryEndPoint(new ViewPlayerHistoryUseCase(store()))
        ).start();
    }

    private static MatchStore store() {
        return new PostgresMatchStore(System.getenv("DATABASE_URL"));
    }

    private static GameClient gameClient(String address) {
        return new HttpGameClient(address);
    }

    private static TimeReader timeReader() {
        return new SystemTimeReader();
    }
}
