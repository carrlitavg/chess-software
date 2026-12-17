package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class CloseTimedOutMatchesUseCaseTest {
    private final FakeTimeReader timeReader = new FakeTimeReader();
    private final FakeMatchStore store = new FakeMatchStore();

    @Test
    void when_the_time_of_white_runs_out_black_wins() {
        store.save(startedMatch());
        timeReader.advance(Duration.ofMinutes(4));
        useCase().execute();
        assertEquals("black", store.load("match1").winnerId());
    }

    @Test
    void a_match_with_time_left_keeps_playing() {
        store.save(startedMatch());
        timeReader.advance(Duration.ofMinutes(1));
        useCase().execute();
        assertNull(store.load("match1").winnerId());
    }

    @Test
    void a_waiting_match_is_not_closed() {
        store.save(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        timeReader.advance(Duration.ofMinutes(4));
        useCase().execute();
        assertNull(store.load("match1").winnerId());
    }

    @Test
    void a_finished_match_keeps_its_winner() {
        store.save(startedMatch().leave("black"));
        timeReader.advance(Duration.ofMinutes(4));
        useCase().execute();
        assertEquals("white", store.load("match1").winnerId());
    }

    @Test
    void when_the_rival_cannot_checkmate_the_match_is_a_draw() {
        store.save(startedMatch());
        timeReader.advance(Duration.ofMinutes(4));
        new CloseTimedOutMatchesUseCase(store, new FakeGameClient("Playing", false), timeReader).execute();
        assertEquals(Match.DRAW, store.load("match1").winnerId());
    }

    private CloseTimedOutMatchesUseCase useCase() {
        return new CloseTimedOutMatchesUseCase(store, new FakeGameClient(), timeReader);
    }

    private Match startedMatch() {
        return Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now()));
    }
}
