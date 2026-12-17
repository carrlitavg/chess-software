package software.ulpgc.chess.player.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.model.Player;

import static org.junit.jupiter.api.Assertions.*;

public class ViewPlayerUseCaseTest {
    @Test
    void should_return_the_saved_player() {
        FakePlayerStore store = new FakePlayerStore();
        Player player = new Player("player1", "carla");
        store.save(player);
        assertEquals(player, new ViewPlayerUseCase(store).execute("player1"));
    }

    @Test
    void viewing_a_player_that_does_not_exist_should_fail() {
        ViewPlayerUseCase useCase = new ViewPlayerUseCase(new FakePlayerStore());
        assertThrows(PlayerNotFoundException.class, () -> useCase.execute("missing"));
    }
}
