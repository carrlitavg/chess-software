package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.infrastructure.adapters.FileGameStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class ViewGameUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_whole_game_with_its_moves() {
        FileGameStore store = new FileGameStore(folder);
        Game game = Game.empty().add(new Move(at("e2"), at("e4")));
        store.save("game1", game);
        assertEquals(game, new ViewGameUseCase(store).execute("game1"));
    }
}
