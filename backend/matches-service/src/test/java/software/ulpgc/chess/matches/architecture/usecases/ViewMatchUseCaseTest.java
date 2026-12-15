package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.SqliteMatchStore;

import java.nio.file.Path;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class ViewMatchUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_saved_match() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        Match match = Match.open("match1", "white", ClockMode.Classical, Instant.EPOCH);
        store.save(match);
        assertEquals(match, new ViewMatchUseCase(store).execute("match1"));
    }

    @Test
    void viewing_a_match_that_does_not_exist_should_fail() {
        ViewMatchUseCase useCase = new ViewMatchUseCase(new SqliteMatchStore(folder.resolve("test.db")));
        assertThrows(MatchNotFoundException.class, () -> useCase.execute("missing"));
    }
}
