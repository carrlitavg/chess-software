package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.SqliteMatchStore;

import java.nio.file.Path;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ViewPlayerHistoryUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_played_matches_of_the_player_with_white_or_black() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        Match asWhite = Match.open("match1", "ana", ClockMode.Blitz, Instant.EPOCH).join("luis", "game1", ClockState.start(ClockMode.Blitz, Instant.now()));
        Match asBlack = Match.open("match2", "luis", ClockMode.Rapid, Instant.EPOCH).join("ana", "game2", ClockState.start(ClockMode.Blitz, Instant.now())).leave("ana");
        store.save(asWhite);
        store.save(asBlack);
        List<Match> history = new ViewPlayerHistoryUseCase(store).execute("ana");
        assertEquals(2, history.size());
        assertTrue(history.contains(asWhite));
        assertTrue(history.contains(asBlack));
    }

    @Test
    void should_not_return_waiting_matches_nor_matches_of_other_players() {
        SqliteMatchStore store = new SqliteMatchStore(folder.resolve("test.db"));
        store.save(Match.open("match1", "ana", ClockMode.Blitz, Instant.EPOCH));
        store.save(Match.open("match2", "luis", ClockMode.Blitz, Instant.EPOCH).join("pepe", "game1", ClockState.start(ClockMode.Blitz, Instant.now())));
        assertTrue(new ViewPlayerHistoryUseCase(store).execute("ana").isEmpty());
    }
}
