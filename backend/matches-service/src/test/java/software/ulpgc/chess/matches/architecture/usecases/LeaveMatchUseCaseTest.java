package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.SqliteMatchStore;

import java.nio.file.Path;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class LeaveMatchUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void when_a_player_leaves_the_other_one_wins() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now())));
        new LeaveMatchUseCase(store).execute("match1", "white");
        assertEquals("black", store.load("match1").winnerId());
    }

    @Test
    void someone_who_does_not_play_cannot_leave() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now())));
        assertThrows(NotMatchPlayerException.class, () -> new LeaveMatchUseCase(store).execute("match1", "other"));
    }

    @Test
    void a_match_without_rival_cannot_be_left() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        assertThrows(MatchNotStartedException.class, () -> new LeaveMatchUseCase(store).execute("match1", "white"));
    }

    @Test
    void a_finished_match_cannot_be_left_again() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now())).leave("black"));
        assertThrows(MatchFinishedException.class, () -> new LeaveMatchUseCase(store).execute("match1", "white"));
        assertEquals("white", store.load("match1").winnerId());
    }

    private SqliteMatchStore storeWith(Match match) {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        store.save(match);
        return store;
    }
}
