package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.InvalidMoveException;
import software.ulpgc.chess.game.architecture.domain.Referee;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.GameReport;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.ports.GameStore;

public class MovePieceUseCase {
    private final GameStore store;
    private final Referee referee;

    public MovePieceUseCase(GameStore store, Referee referee) {
        this.store = store;
        this.referee = referee;
    }

    public GameReport execute(String id, Move move) {
        Game game = play(store.load(id), move);
        store.save(id, game);
        return referee.reportOf(game);
    }

    private Game play(Game game, Move move) {
        if (!referee.allows(game.position(), move)) {
            throw new InvalidMoveException("Invalid move");
        }
        return game.add(move);
    }
}
