package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.SqliteMatchStore;

import java.nio.file.Path;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class CancelMatchUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void the_player_who_opened_it_can_cancel_it_and_it_disappears() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        new CancelMatchUseCase(store).execute("match1", "white");
        assertThrows(MatchNotFoundException.class, () -> store.load("match1"));
    }

    @Test
    void someone_else_cannot_cancel_it() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        assertThrows(NotMatchPlayerException.class, () -> new CancelMatchUseCase(store).execute("match1", "other"));
    }

    @Test
    void a_match_with_rival_cannot_be_cancelled() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now())));
        assertThrows(MatchFullException.class, () -> new CancelMatchUseCase(store).execute("match1", "white"));
        assertEquals("black", store.load("match1").blackId());
    }

    private SqliteMatchStore storeWith(Match match) {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        store.save(match);
        return store;
    }
}
