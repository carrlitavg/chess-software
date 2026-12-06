package software.ulpgc.chess.matches.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class FileMatchStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_match_it_saved() {
        FileMatchStore store = new FileMatchStore(folder);
        Match match = Match.open("match1", "white", ClockMode.Blitz).join("black", "game1");
        store.save(match);
        assertEquals(match, store.load("match1"));
    }

    @Test
    void should_load_a_waiting_match_without_black_player_nor_game() {
        FileMatchStore store = new FileMatchStore(folder);
        Match match = Match.open("match1", "white", ClockMode.Rapid);
        store.save(match);
        assertEquals(match, store.load("match1"));
        assertTrue(store.load("match1").isWaiting());
    }

    @Test
    void saving_again_should_replace_the_old_match() {
        FileMatchStore store = new FileMatchStore(folder);
        store.save(Match.open("match1", "white", ClockMode.Blitz));
        Match match = Match.open("match1", "white", ClockMode.Blitz).join("black", "game1");
        store.save(match);
        assertEquals(match, store.load("match1"));
    }

    @Test
    void loading_a_match_that_does_not_exist_should_fail() {
        FileMatchStore store = new FileMatchStore(folder);
        assertThrows(MatchNotFoundException.class, () -> store.load("missing"));
    }
}
