package software.ulpgc.chess.player.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.model.Player;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class SqlitePlayerStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_player_it_saved() {
        SqlitePlayerStore store = new SqlitePlayerStore(folder.resolve("test.db"));
        Player player = new Player("player1", "carla");
        store.save(player);
        assertEquals(player, store.load("player1"));
    }

    @Test
    void saving_again_should_replace_the_old_player() {
        SqlitePlayerStore store = new SqlitePlayerStore(folder.resolve("test.db"));
        store.save(new Player("player1", "carla"));
        Player player = new Player("player1", "carlita");
        store.save(player);
        assertEquals(player, store.load("player1"));
    }

    @Test
    void loading_a_player_that_does_not_exist_should_fail() {
        SqlitePlayerStore store = new SqlitePlayerStore(folder.resolve("test.db"));
        assertThrows(PlayerNotFoundException.class, () -> store.load("missing"));
    }
}
