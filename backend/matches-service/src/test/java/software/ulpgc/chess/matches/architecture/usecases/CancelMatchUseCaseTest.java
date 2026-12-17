package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.model.Match;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class CancelMatchUseCaseTest {
    @Test
    void the_player_who_opened_it_can_cancel_it_and_it_disappears() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        new CancelMatchUseCase(store, new FakeSessionClient()).execute("match1", "white");
        assertThrows(MatchNotFoundException.class, () -> store.load("match1"));
    }

    @Test
    void someone_else_cannot_cancel_it() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH));
        assertThrows(NotMatchPlayerException.class, () -> new CancelMatchUseCase(store, new FakeSessionClient()).execute("match1", "other"));
    }

    @Test
    void a_match_with_rival_cannot_be_cancelled() {
        FakeMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now())));
        assertThrows(MatchFullException.class, () -> new CancelMatchUseCase(store, new FakeSessionClient()).execute("match1", "white"));
        assertEquals("black", store.load("match1").blackId());
    }

    private FakeMatchStore storeWith(Match match) {
        FakeMatchStore store = new FakeMatchStore();
        store.save(match);
        return store;
    }
}
