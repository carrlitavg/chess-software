package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.game.architecture.domain.*;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.infrastructure.adapters.FileGameStore;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class MovePieceUseCaseTest {
    @TempDir
    Path folder;

    private final List<Rule> rules = List.of(new TurnRule(), new CaptureRule(), new PawnRule(), new KnightRule());

    @Test
    void valid_move_should_be_saved() {
        FileGameStore store = new FileGameStore(folder);
        store.save("game1", Game.empty());
        new MovePieceUseCase(store, rules).execute("game1", new Move(at("e2"), at("e4")));
        assertEquals(Game.empty().add(new Move(at("e2"), at("e4"))), store.load("game1"));
    }

    @Test
    void invalid_move_should_throw_and_not_be_saved() {
        FileGameStore store = new FileGameStore(folder);
        store.save("game1", Game.empty());
        MovePieceUseCase useCase = new MovePieceUseCase(store, rules);
        assertThrows(InvalidMoveException.class, () -> useCase.execute("game1", new Move(at("e7"), at("e5"))));
        assertEquals(Game.empty(), store.load("game1"));
    }
}
