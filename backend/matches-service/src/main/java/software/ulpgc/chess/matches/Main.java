package software.ulpgc.chess.matches;

import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.clock.infrastructure.adapters.SystemTimeReader;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;
import software.ulpgc.chess.matches.architecture.ports.SessionClient;
import software.ulpgc.chess.matches.architecture.usecases.*;
import software.ulpgc.chess.matches.infrastructure.adapters.PostgresMatchStore;
import software.ulpgc.chess.matches.infrastructure.adapters.FlagFallWatcher;
import software.ulpgc.chess.matches.infrastructure.adapters.HttpGameClient;
import software.ulpgc.chess.matches.infrastructure.adapters.HttpSessionClient;
import software.ulpgc.chess.matches.infrastructure.adapters.Webservice;
import software.ulpgc.chess.matches.infrastructure.adapters.endpoints.*;

public class Main {
    static void main(String[] args) {
        new FlagFallWatcher(new CloseTimedOutMatchesUseCase(store(), gameClient(args[2]), timeReader())).start();
        new Webservice(args[0], Integer.parseInt(args[1]),
                new OpenMatchEndPoint(new OpenMatchUseCase(store(), sessionClient(args[3], args[4]), timeReader())),
                new ViewWaitingMatchesEndPoint(new ViewWaitingMatchesUseCase(store())),
                new ViewMatchEndPoint(new ViewMatchUseCase(store())),
                new ViewMatchGameEndPoint(new ViewMatchGameUseCase(store(), gameClient(args[2]))),
                new JoinMatchEndPoint(new JoinMatchUseCase(store(), sessionClient(args[3], args[4]), gameClient(args[2]), timeReader())),
                new MoveInMatchEndPoint(new MoveInMatchUseCase(store(), sessionClient(args[3], args[4]), gameClient(args[2]), timeReader())),
                new LeaveMatchEndPoint(new LeaveMatchUseCase(store(), sessionClient(args[3], args[4]))),
                new CancelMatchEndPoint(new CancelMatchUseCase(store(), sessionClient(args[3], args[4]))),
                new ViewPlayerHistoryEndPoint(new ViewPlayerHistoryUseCase(store()))
        ).start();
    }

    private static MatchStore store() {
        return new PostgresMatchStore(System.getenv("DATABASE_URL"));
    }

    private static GameClient gameClient(String address) {
        return new HttpGameClient(address);
    }

    private static SessionClient sessionClient(String loginAddress, String userAddress) {
        return new HttpSessionClient(loginAddress, userAddress);
    }

    private static TimeReader timeReader() {
        return new SystemTimeReader();
    }
}
