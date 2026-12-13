package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.InvalidMoveException;
import software.ulpgc.chess.game.architecture.domain.Arbiter;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.GameReport;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.ports.GameStore;

public class MovePieceUseCase {
    private final GameStore store;
    private final Arbiter arbiter;

    public MovePieceUseCase(GameStore store, Arbiter arbiter) {
        this.store = store;
        this.arbiter = arbiter;
    }

    public GameReport execute(String id, Move move) {
        Game game = play(store.load(id), move);
        store.save(id, game);
        return arbiter.reportOf(game);
    }

    private Game play(Game game, Move move) {
        if (!arbiter.allows(game.position(), move)) {
            throw new InvalidMoveException("Invalid move");
        }
        return game.add(move);
    }
}
