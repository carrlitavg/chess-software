package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.infrastructure.adapters.SqliteGameStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class CreateGameUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_save_an_empty_game_with_the_returned_id() {
        SqliteGameStore store = new SqliteGameStore(folder.resolve("test.db"));
        String id = new CreateGameUseCase(store).execute();
        assertEquals(Game.empty(), store.load(id));
    }

    @Test
    void two_games_should_have_different_ids() {
        CreateGameUseCase useCase = new CreateGameUseCase(new SqliteGameStore(folder.resolve("test.db")));
        assertNotEquals(useCase.execute(), useCase.execute());
    }
}
