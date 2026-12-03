package software.ulpgc.chess.player.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.player.infrastructure.adapters.FilePlayerStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class CreatePlayerUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_save_a_player_with_the_returned_id_and_the_given_name() {
        FilePlayerStore store = new FilePlayerStore(folder);
        String id = new CreatePlayerUseCase(store).execute("carla");
        assertEquals("carla", store.load(id).name());
    }

    @Test
    void two_players_should_have_different_ids() {
        CreatePlayerUseCase useCase = new CreatePlayerUseCase(new FilePlayerStore(folder));
        assertNotEquals(useCase.execute("carla"), useCase.execute("carla"));
    }
}
