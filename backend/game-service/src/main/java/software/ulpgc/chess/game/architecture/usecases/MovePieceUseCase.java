package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.InvalidMoveException;
import software.ulpgc.chess.game.architecture.domain.MoveValidator;
import software.ulpgc.chess.game.architecture.domain.Rule;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.model.Position;
import software.ulpgc.chess.game.architecture.ports.GameStore;

import java.util.List;

public class MovePieceUseCase {
    private final GameStore store;
    private final List<Rule> rules;

    public MovePieceUseCase(GameStore store, List<Rule> rules) {
        this.store = store;
        this.rules = rules;
    }

    public Game execute(String id, Move move) {
        Game game = play(store.load(id), move);
        store.save(id, game);
        return game;
    }

    private Game play(Game game, Move move) {
        if (!isValid(game, move)) {
            throw new InvalidMoveException("Invalid move");
        }
        return game.add(move);
    }

    private boolean isValid(Game game, Move move) {
        Position position = game.position();
        MoveValidator validator = new MoveValidator(position, rules);
        return validator.isValid(move);
    }
}
