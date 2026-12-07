package software.ulpgc.chess.matches.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.matches.architecture.domain.MatchFinishedException;
import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.domain.NotMatchPlayerException;
import software.ulpgc.chess.matches.architecture.domain.NotPlayerTurnException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.infrastructure.adapters.FileMatchStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class MoveInMatchUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void after_white_moves_it_is_black_turn() {
        FileMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz).join("black", "game1"));
        useCase(store).execute("match1", "white", "e2", "e4");
        assertTrue(store.load("match1").isTurnOf("black"));
    }

    @Test
    void someone_who_does_not_play_cannot_move() {
        FileMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz).join("black", "game1"));
        assertThrows(NotMatchPlayerException.class, () -> useCase(store).execute("match1", "other", "e2", "e4"));
    }

    @Test
    void nobody_can_move_in_a_match_without_rival() {
        FileMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz));
        assertThrows(MatchNotStartedException.class, () -> useCase(store).execute("match1", "white", "e2", "e4"));
    }

    @Test
    void nobody_can_move_in_a_finished_match() {
        FileMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz).join("black", "game1").leave("black"));
        assertThrows(MatchFinishedException.class, () -> useCase(store).execute("match1", "white", "e2", "e4"));
    }

    @Test
    void black_cannot_move_in_white_turn() {
        FileMatchStore store = storeWith(Match.open("match1", "white", ClockMode.Blitz).join("black", "game1"));
        assertThrows(NotPlayerTurnException.class, () -> useCase(store).execute("match1", "black", "e7", "e5"));
        assertTrue(store.load("match1").isTurnOf("white"));
    }

    private MoveInMatchUseCase useCase(FileMatchStore store) {
        return new MoveInMatchUseCase(store, new FakeGameClient());
    }

    private FileMatchStore storeWith(Match match) {
        FileMatchStore store = new FileMatchStore(folder);
        store.save(match);
        return store;
    }
}
