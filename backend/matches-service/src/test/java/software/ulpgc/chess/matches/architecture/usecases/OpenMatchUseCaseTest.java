package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.FileMatchStore;

import java.nio.file.Path;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class OpenMatchUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_save_a_waiting_match_with_the_given_white_player_and_clock_mode() {
        FileMatchStore store = new FileMatchStore(folder);
        String id = new OpenMatchUseCase(store, new FakeTimeReader()).execute("white", ClockMode.Rapid);
        Match match = store.load(id);
        assertEquals("white", match.whiteId());
        assertEquals(ClockMode.Rapid, match.clockMode());
        assertTrue(match.isWaiting());
    }

    @Test
    void should_save_the_date_when_the_match_was_opened() {
        FileMatchStore store = new FileMatchStore(folder);
        String id = new OpenMatchUseCase(store, new FakeTimeReader()).execute("white", ClockMode.Rapid);
        assertEquals(Instant.parse("2026-01-01T12:00:00Z"), store.load(id).openedAt());
    }

    @Test
    void two_matches_should_have_different_ids() {
        OpenMatchUseCase useCase = new OpenMatchUseCase(new FileMatchStore(folder), new FakeTimeReader());
        assertNotEquals(useCase.execute("white", ClockMode.Blitz), useCase.execute("white", ClockMode.Blitz));
    }
}
