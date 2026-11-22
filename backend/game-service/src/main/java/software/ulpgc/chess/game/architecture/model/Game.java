package software.ulpgc.chess.game.architecture.model;

import java.util.ArrayList;
import java.util.List;

public record Game(List<Move> moves) {
    public static Game empty() {
        return new Game(List.of());
    }

    public Game add(Move move) {
        List<Move> newMoves = new ArrayList<>(moves);
        newMoves.add(move);
        return new Game(List.copyOf(newMoves));
    }

    public Position position() {
        Position position = Position.initial();
        for (Move move : moves) {
            position = position.next(move);
        }
        return position;
    }
}
