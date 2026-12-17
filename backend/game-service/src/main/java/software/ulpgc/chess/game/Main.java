package software.ulpgc.chess.game;

import software.ulpgc.chess.game.architecture.domain.*;
import software.ulpgc.chess.game.architecture.ports.GameStore;
import software.ulpgc.chess.game.architecture.usecases.ViewMatingMaterialUseCase;
import software.ulpgc.chess.game.architecture.usecases.CreateGameUseCase;
import software.ulpgc.chess.game.architecture.usecases.MovePieceUseCase;
import software.ulpgc.chess.game.architecture.usecases.ViewGameUseCase;
import software.ulpgc.chess.game.infrastructure.adapters.PostgresGameStore;
import software.ulpgc.chess.game.infrastructure.adapters.Webservice;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.ViewMatingMaterialEndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.CreateGameEndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.MovePieceEndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.MovePieceV1EndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.ViewGameEndPoint;
import software.ulpgc.chess.game.infrastructure.adapters.endpoints.ViewGameV1EndPoint;

import java.util.List;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new CreateGameEndPoint(new CreateGameUseCase(store())),
                new ViewGameV1EndPoint(new ViewGameUseCase(store(), arbiter())),
                new MovePieceV1EndPoint(new MovePieceUseCase(store(), arbiter())),
                new ViewGameEndPoint(new ViewGameUseCase(store(), arbiter())),
                new MovePieceEndPoint(new MovePieceUseCase(store(), arbiter())),
                new ViewMatingMaterialEndPoint(new ViewMatingMaterialUseCase(store()))
        ).start();
    }

    private static GameStore store() {
        return new PostgresGameStore(System.getenv("DATABASE_URL"));
    }

    private static Arbiter arbiter() {
        return new Arbiter(rules());
    }

    private static List<Rule> rules() {
        return List.of(new TurnRule(), new CaptureRule(), new KnightRule(), new KingRule(),
                new RookRule(), new BishopRule(), new QueenRule(), new PawnRule(), new CastlingRule(), new KingSafetyRule());
    }
}
