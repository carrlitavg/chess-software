package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.game.architecture.domain.*;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.GameReport;
import software.ulpgc.chess.game.architecture.model.GameStatus;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.infrastructure.adapters.SqliteGameStore;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class MovePieceUseCaseTest {
    @TempDir
    Path folder;

    private final Arbiter arbiter = new Arbiter(List.of(new TurnRule(), new CaptureRule(), new KnightRule(), new KingRule(),
            new RookRule(), new BishopRule(), new QueenRule(), new PawnRule(), new CastlingRule(), new KingSafetyRule()));

    @Test
    void valid_move_should_be_saved() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        store.save("game1", Game.empty());
        GameReport report = new MovePieceUseCase(store, arbiter).execute("game1", new Move(at("e2"), at("e4")));
        assertEquals(GameStatus.Playing, report.status());
        assertEquals(Game.empty().add(new Move(at("e2"), at("e4"))), store.load("game1"));
    }

    @Test
    void invalid_move_should_throw_and_not_be_saved() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        store.save("game1", Game.empty());
        MovePieceUseCase useCase = new MovePieceUseCase(store, arbiter);
        assertThrows(InvalidMoveException.class, () -> useCase.execute("game1", new Move(at("e7"), at("e5"))));
        assertEquals(Game.empty(), store.load("game1"));
    }

    @Test
    void after_checkmate_the_report_should_say_so() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        store.save("game1", Game.empty()
                .add(new Move(at("f2"), at("f3"))).add(new Move(at("e7"), at("e5")))
                .add(new Move(at("g2"), at("g4"))));
        GameReport report = new MovePieceUseCase(store, arbiter).execute("game1", new Move(at("d8"), at("h4")));
        assertEquals(GameStatus.Checkmate, report.status());
    }
}
