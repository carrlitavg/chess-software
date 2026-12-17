package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class ViewMatchGameUseCaseTest {
    @Test
    void should_return_the_game_of_the_match() {
        FakeMatchStore store = new FakeMatchStore();
        store.save(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.EPOCH)));
        assertEquals("{\"moves\":[],\"status\":\"Playing\"}", new ViewMatchGameUseCase(store, new FakeGameClient()).execute("match1"));
    }

    @Test
    void a_match_without_rival_has_no_game_yet() {
        FakeMatchStore store = new FakeMatchStore();
        store.save(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        assertThrows(MatchNotStartedException.class, () -> new ViewMatchGameUseCase(store, new FakeGameClient()).execute("match1"));
    }
}
