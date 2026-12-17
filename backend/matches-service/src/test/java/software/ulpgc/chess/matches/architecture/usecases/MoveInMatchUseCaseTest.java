package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.domain.TimeOutException;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockSide;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.domain.NotPlayerTurnException;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class MoveInMatchUseCaseTest {
    private final FakeTimeReader timeReader = new FakeTimeReader();

    @Test
    void after_white_moves_it_is_black_turn() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        useCase(store).execute("match1", "white", "e2", "e4", "Queen");
        assertTrue(store.load("match1").isTurnOf("black"));
    }

    @Test
    void someone_who_does_not_play_cannot_move() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        assertThrows(NotMatchPlayerException.class, () -> useCase(store).execute("match1", "other", "e2", "e4", "Queen"));
    }

    @Test
    void nobody_can_move_in_a_match_without_rival() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        assertThrows(MatchNotStartedException.class, () -> useCase(store).execute("match1", "white", "e2", "e4", "Queen"));
    }

    @Test
    void nobody_can_move_in_a_finished_match() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())).leave("black"));
        assertThrows(MatchFinishedException.class, () -> useCase(store).execute("match1", "white", "e2", "e4", "Queen"));
    }

    @Test
    void black_cannot_move_in_white_turn() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        assertThrows(NotPlayerTurnException.class, () -> useCase(store).execute("match1", "black", "e7", "e5", "Queen"));
        assertTrue(store.load("match1").isTurnOf("white"));
    }

    @Test
    void after_white_moves_the_clock_runs_for_black() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        useCase(store).execute("match1", "white", "e2", "e4", "Queen");
        assertEquals(ClockSide.Black, store.load("match1").clock().turn());
    }

    @Test
    void when_white_runs_out_of_time_white_cannot_move() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        timeReader.advance(Duration.ofMinutes(4));
        assertThrows(TimeOutException.class, () -> useCase(store).execute("match1", "white", "e2", "e4", "Queen"));
        assertNull(store.load("match1").winnerId());
    }

    @Test
    void after_checkmate_the_player_who_moved_wins() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        new MoveInMatchUseCase(store, new FakeSessionClient(), new FakeGameClient("Checkmate"), timeReader).execute("match1", "white", "d1", "h5", "Queen");
        assertEquals("white", store.load("match1").winnerId());
    }

    @Test
    void after_stalemate_the_match_is_a_draw() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        new MoveInMatchUseCase(store, new FakeSessionClient(), new FakeGameClient("Stalemate"), timeReader).execute("match1", "white", "d1", "h5", "Queen");
        assertEquals(Match.DRAW, store.load("match1").winnerId());
    }

    private MoveInMatchUseCase useCase(FakeMatchStore store) {
        return new MoveInMatchUseCase(store, new FakeSessionClient(), new FakeGameClient(), timeReader);
    }

    private FakeMatchStore storeWith(Match match) {
        FakeMatchStore store = new FakeMatchStore();
        store.save(match);
        return store;
    }
}
