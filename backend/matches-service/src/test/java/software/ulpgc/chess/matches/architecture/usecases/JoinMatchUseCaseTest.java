package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.domain.MatchFullException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.FileMatchStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class JoinMatchUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void joining_should_save_the_black_player_and_the_new_game() {
        FileMatchStore store = new FileMatchStore(folder);
        String matchId = new OpenMatchUseCase(store).execute("white", ClockMode.Blitz);
        String gameId = new JoinMatchUseCase(store, new FakeGameCreator()).execute(matchId, "black");
        Match match = store.load(matchId);
        assertEquals("game1", gameId);
        assertEquals("black", match.blackId());
        assertEquals("game1", match.gameId());
        assertFalse(match.isWaiting());
    }

    @Test
    void joining_a_full_match_should_fail() {
        FileMatchStore store = new FileMatchStore(folder);
        String matchId = new OpenMatchUseCase(store).execute("white", ClockMode.Blitz);
        JoinMatchUseCase useCase = new JoinMatchUseCase(store, new FakeGameCreator());
        useCase.execute(matchId, "black");
        assertThrows(MatchFullException.class, () -> useCase.execute(matchId, "other"));
    }

    @Test
    void joining_a_match_that_does_not_exist_should_fail() {
        JoinMatchUseCase useCase = new JoinMatchUseCase(new FileMatchStore(folder), new FakeGameCreator());
        assertThrows(MatchNotFoundException.class, () -> useCase.execute("missing", "black"));
    }
}
