package software.ulpgc.chess.game.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.domain.Arbiter;
import software.ulpgc.chess.game.architecture.domain.TurnRule;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.GameReport;
import software.ulpgc.chess.game.architecture.model.GameStatus;
import software.ulpgc.chess.game.architecture.model.Move;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class ViewGameUseCaseTest {
    @Test
    void should_return_the_whole_game_with_its_moves() {
        FakeGameStore store = new FakeGameStore();
        Game game = Game.empty().add(new Move(at("e2"), at("e4")));
        store.save("game1", game);
        GameReport report = new ViewGameUseCase(store, new Arbiter(List.of(new TurnRule()))).execute("game1");
        assertEquals(game.moves(), report.moves());
        assertEquals(GameStatus.Playing, report.status());
    }
}
