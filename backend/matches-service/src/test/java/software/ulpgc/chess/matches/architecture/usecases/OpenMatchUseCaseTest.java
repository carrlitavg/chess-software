package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class OpenMatchUseCaseTest {
    @Test
    void should_save_a_waiting_match_with_the_given_white_player_and_clock_mode() {
        FakeMatchStore store = new FakeMatchStore();
        String id = new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("white", ClockMode.Rapid);
        Match match = store.load(id);
        assertEquals("white", match.whiteId());
        assertEquals(ClockMode.Rapid, match.clockMode());
        assertTrue(match.isWaiting());
    }

    @Test
    void should_save_the_date_when_the_match_was_opened() {
        FakeMatchStore store = new FakeMatchStore();
        String id = new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("white", ClockMode.Rapid);
        assertEquals(Instant.parse("2026-01-01T12:00:00Z"), store.load(id).openedAt());
    }

    @Test
    void two_matches_should_have_different_ids() {
        OpenMatchUseCase useCase = new OpenMatchUseCase(new FakeMatchStore(), new FakeSessionClient(), new FakeTimeReader());
        assertNotEquals(useCase.execute("white", ClockMode.Blitz), useCase.execute("white", ClockMode.Blitz));
    }

    @Test
    void an_invalid_session_cannot_open_a_match() {
        FakeMatchStore store = new FakeMatchStore();
        assertThrows(InvalidSessionException.class, () -> new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("invalid", ClockMode.Rapid));
        assertTrue(store.loadAll().isEmpty());
    }
}
