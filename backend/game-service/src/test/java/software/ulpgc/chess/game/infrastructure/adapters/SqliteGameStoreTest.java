package software.ulpgc.chess.game.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.Move;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class SqliteGameStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_game_it_saved() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        Game game = Game.empty()
                .add(new Move(at("e2"), at("e4")))
                .add(new Move(at("e7"), at("e5")));
        store.save("game1", game);
        assertEquals(game, store.load("game1"));
    }

    @Test
    void saving_again_should_replace_the_old_game() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        store.save("game1", Game.empty());
        Game game = Game.empty().add(new Move(at("e2"), at("e4")));
        store.save("game1", game);
        assertEquals(game, store.load("game1"));
    }

    @Test
    void loading_a_game_that_does_not_exist_should_fail() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        assertThrows(GameNotFoundException.class, () -> store.load("missing"));
    }
}
