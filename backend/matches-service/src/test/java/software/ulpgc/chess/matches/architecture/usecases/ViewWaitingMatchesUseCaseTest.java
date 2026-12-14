package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.FileMatchStore;

import java.nio.file.Path;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ViewWaitingMatchesUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_only_the_matches_waiting_for_a_rival() {
        FileMatchStore store = new FileMatchStore(folder);
        Match waiting = Match.open("match1", "white", ClockMode.Blitz, Instant.EPOCH);
        store.save(waiting);
        store.save(Match.open("match2", "other", ClockMode.Rapid, Instant.EPOCH).join("black", "game1", ClockState.start(ClockMode.Blitz, Instant.now())));
        assertEquals(List.of(waiting), new ViewWaitingMatchesUseCase(store).execute());
    }

    @Test
    void without_matches_should_return_an_empty_list() {
        assertTrue(new ViewWaitingMatchesUseCase(new FileMatchStore(folder)).execute().isEmpty());
    }
}
