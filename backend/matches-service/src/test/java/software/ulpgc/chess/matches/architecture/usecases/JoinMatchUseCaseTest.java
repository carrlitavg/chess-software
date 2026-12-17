package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockSide;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.AlreadyInMatchException;
import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;

import static org.junit.jupiter.api.Assertions.*;

public class JoinMatchUseCaseTest {
    @Test
    void joining_should_save_the_black_player_and_the_new_game() {
        FakeMatchStore store = new FakeMatchStore();
        String matchId = new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("white", ClockMode.Blitz);
        String gameId = new JoinMatchUseCase(store, new FakeSessionClient(), new FakeGameClient(), new FakeTimeReader()).execute(matchId, "black");
        Match match = store.load(matchId);
        assertEquals("game1", gameId);
        assertEquals("black", match.blackId());
        assertEquals("game1", match.gameId());
        assertFalse(match.isWaiting());
    }

    @Test
    void joining_should_start_the_clock_with_white_turn() {
        FakeMatchStore store = new FakeMatchStore();
        String matchId = new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("white", ClockMode.Blitz);
        new JoinMatchUseCase(store, new FakeSessionClient(), new FakeGameClient(), new FakeTimeReader()).execute(matchId, "black");
        ClockState clock = store.load(matchId).clock();
        assertEquals(ClockMode.Blitz.initialTime(), clock.white());
        assertEquals(ClockSide.White, clock.turn());
    }

    @Test
    void joining_a_full_match_should_fail() {
        FakeMatchStore store = new FakeMatchStore();
        String matchId = new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("white", ClockMode.Blitz);
        JoinMatchUseCase useCase = new JoinMatchUseCase(store, new FakeSessionClient(), new FakeGameClient(), new FakeTimeReader());
        useCase.execute(matchId, "black");
        assertThrows(MatchFullException.class, () -> useCase.execute(matchId, "other"));
    }

    @Test
    void joining_a_match_that_does_not_exist_should_fail() {
        JoinMatchUseCase useCase = new JoinMatchUseCase(new FakeMatchStore(), new FakeSessionClient(), new FakeGameClient(), new FakeTimeReader());
        assertThrows(MatchNotFoundException.class, () -> useCase.execute("missing", "black"));
    }

    @Test
    void a_player_cannot_join_their_own_match() {
        FakeMatchStore store = new FakeMatchStore();
        String matchId = new OpenMatchUseCase(store, new FakeSessionClient(), new FakeTimeReader()).execute("white", ClockMode.Blitz);
        assertThrows(AlreadyInMatchException.class, () -> new JoinMatchUseCase(store, new FakeSessionClient(), new FakeGameClient(), new FakeTimeReader()).execute(matchId, "white"));
        assertTrue(store.load(matchId).isWaiting());
    }
}
