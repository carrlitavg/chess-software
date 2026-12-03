package software.ulpgc.chess.player.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {
    @Test
    void player_should_keep_its_id_and_name() {
        Player player = new Player("1", "carla");
        assertEquals("1", player.id());
        assertEquals("carla", player.name());
    }

    @Test
    void players_with_same_id_and_name_should_be_equal() {
        assertEquals(new Player("1", "carla"), new Player("1", "carla"));
    }
}
