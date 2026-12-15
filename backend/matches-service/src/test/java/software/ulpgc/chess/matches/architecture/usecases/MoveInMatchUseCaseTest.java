package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.domain.TimeOutException;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockSide;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.domain.NotPlayerTurnException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.SqliteMatchStore;

import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class MoveInMatchUseCaseTest {
    @TempDir
    Path folder;
    private final FakeTimeReader timeReader = new FakeTimeReader();

    @Test
    void after_white_moves_it_is_black_turn() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        useCase(store).execute("match1", "white", "e2", "e4");
        assertTrue(store.load("match1").isTurnOf("black"));
    }

    @Test
    void someone_who_does_not_play_cannot_move() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        assertThrows(NotMatchPlayerException.class, () -> useCase(store).execute("match1", "other", "e2", "e4"));
    }

    @Test
    void nobody_can_move_in_a_match_without_rival() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        assertThrows(MatchNotStartedException.class, () -> useCase(store).execute("match1", "white", "e2", "e4"));
    }

    @Test
    void nobody_can_move_in_a_finished_match() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())).leave("black"));
        assertThrows(MatchFinishedException.class, () -> useCase(store).execute("match1", "white", "e2", "e4"));
    }

    @Test
    void black_cannot_move_in_white_turn() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        assertThrows(NotPlayerTurnException.class, () -> useCase(store).execute("match1", "black", "e7", "e5"));
        assertTrue(store.load("match1").isTurnOf("white"));
    }

    @Test
    void after_white_moves_the_clock_runs_for_black() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        useCase(store).execute("match1", "white", "e2", "e4");
        assertEquals(ClockSide.Black, store.load("match1").clock().turn());
    }

    @Test
    void when_white_runs_out_of_time_black_wins() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        timeReader.advance(Duration.ofMinutes(4));
        assertThrows(TimeOutException.class, () -> useCase(store).execute("match1", "white", "e2", "e4"));
        assertEquals("black", store.load("match1").winnerId());
    }

    @Test
    void after_checkmate_the_player_who_moved_wins() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        new MoveInMatchUseCase(store, new FakeGameClient("Checkmate"), timeReader).execute("match1", "white", "d1", "h5");
        assertEquals("white", store.load("match1").winnerId());
    }

    @Test
    void after_stalemate_the_match_is_a_draw() {
        SqliteMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, timeReader.now())));
        new MoveInMatchUseCase(store, new FakeGameClient("Stalemate"), timeReader).execute("match1", "white", "d1", "h5");
        assertEquals(Match.DRAW, store.load("match1").winnerId());
    }

    private MoveInMatchUseCase useCase(SqliteMatchStore store) {
        return new MoveInMatchUseCase(store, new FakeGameClient(), timeReader);
    }

    private SqliteMatchStore storeWith(Match match) {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        store.save(match);
        return store;
    }
}
