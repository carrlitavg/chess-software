package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.Game;

import static org.junit.jupiter.api.Assertions.*;

public class CreateGameUseCaseTest {
    @Test
    void should_save_an_empty_game_with_the_returned_id() {
        FakeGameStore store = new FakeGameStore();
        String id = new CreateGameUseCase(store).execute();
        assertEquals(Game.empty(), store.load(id));
    }

    @Test
    void two_games_should_have_different_ids() {
        CreateGameUseCase useCase = new CreateGameUseCase(new FakeGameStore());
        assertNotEquals(useCase.execute(), useCase.execute());
    }
}
