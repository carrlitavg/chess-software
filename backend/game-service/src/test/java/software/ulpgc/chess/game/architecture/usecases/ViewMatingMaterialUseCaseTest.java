package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.Game;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Color.Black;

public class ViewMatingMaterialUseCaseTest {
    @Test
    void a_new_game_has_sufficient_material() {
        FakeGameStore store = new FakeGameStore();
        store.save("game1", Game.empty());
        assertTrue(new ViewMatingMaterialUseCase(store).execute("game1", Black));
    }
}
