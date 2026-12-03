package software.ulpgc.chess.player.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.model.Player;
import software.ulpgc.chess.player.infrastructure.adapters.FilePlayerStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ViewPlayerUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_saved_player() {
        FilePlayerStore store = new FilePlayerStore(folder);
        Player player = new Player("player1", "carla");
        store.save(player);
        assertEquals(player, new ViewPlayerUseCase(store).execute("player1"));
    }

    @Test
    void viewing_a_player_that_does_not_exist_should_fail() {
        ViewPlayerUseCase useCase = new ViewPlayerUseCase(new FilePlayerStore(folder));
        assertThrows(PlayerNotFoundException.class, () -> useCase.execute("missing"));
    }
}
