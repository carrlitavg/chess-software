package software.ulpgc.chess.matches.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.nio.file.Path;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SqliteMatchStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_match_it_saved() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        Match match = Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now()));
        store.save(match);
        assertEquals(match, store.load("match1"));
    }

    @Test
    void should_load_a_waiting_match_without_black_player_nor_game() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        Match match = Match.open("match1", "white", ClockMode.Rapid, Instant.EPOCH);
        store.save(match);
        assertEquals(match, store.load("match1"));
        assertTrue(store.load("match1").isWaiting());
    }

    @Test
    void saving_again_should_replace_the_old_match() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        store.save(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        Match match = Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now()));
        store.save(match);
        assertEquals(match, store.load("match1"));
    }

    @Test
    void loading_a_match_that_does_not_exist_should_fail() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        assertThrows(MatchNotFoundException.class, () -> store.load("missing"));
    }

    @Test
    void load_all_should_return_every_saved_match() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        Match first = Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH);
        Match second = Match.open("match2", "other", ClockMode.Rapid, Instant.EPOCH);
        store.save(first);
        store.save(second);
        List<Match> matches = store.loadAll();
        assertEquals(2, matches.size());
        assertTrue(matches.contains(first));
        assertTrue(matches.contains(second));
    }

    @Test
    void load_all_without_folder_should_return_an_empty_list() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("missing"));
        assertTrue(store.loadAll().isEmpty());
    }

    @Test
    void a_deleted_match_cannot_be_loaded() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        store.save(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        store.delete("match1");
        assertThrows(MatchNotFoundException.class, () -> store.load("match1"));
    }
}
