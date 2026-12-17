package software.ulpgc.chess.player.architecture.usecases;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CreatePlayerUseCaseTest {
    @Test
    void should_save_a_player_with_the_returned_id_and_the_given_name() {
        FakePlayerStore store = new FakePlayerStore();
        String id = new CreatePlayerUseCase(store).execute("carla");
        assertEquals("carla", store.load(id).name());
    }

    @Test
    void two_players_should_have_different_ids() {
        CreatePlayerUseCase useCase = new CreatePlayerUseCase(new FakePlayerStore());
        assertNotEquals(useCase.execute("carla"), useCase.execute("carla"));
    }
}
