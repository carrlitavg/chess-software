package software.ulpgc.chess.game;

import software.ulpgc.chess.game.architecture.domain.*;
import software.ulpgc.chess.game.architecture.ports.GameStore;
import software.ulpgc.chess.game.architecture.usecases.CreateGameUseCase;
import software.ulpgc.chess.game.architecture.usecases.MovePieceUseCase;
import software.ulpgc.chess.game.architecture.usecases.ViewGameUseCase;
import software.ulpgc.chess.game.infrastructure.adapters.FileGameStore;
import software.ulpgc.chess.game.infrastructure.adapters.Webservice;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.CreateGameEndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.MovePieceEndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.ViewGameEndPoint;

import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new CreateGameEndPoint(new CreateGameUseCase(store())),
                new ViewGameEndPoint(new ViewGameUseCase(store(), referee())),
                new MovePieceEndPoint(new MovePieceUseCase(store(), referee()))
        ).start();
    }

    private static GameStore store() {
        return new FileGameStore(Path.of("games"));
    }

    private static Referee referee() {
        return new Referee(rules());
    }

    private static List<Rule> rules() {
        return List.of(new TurnRule(), new CaptureRule(), new KnightRule(), new KingRule(),
                new RookRule(), new BishopRule(), new QueenRule(), new PawnRule(), new CastlingRule(), new KingSafetyRule());
    }
}
