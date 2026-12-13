package software.ulpgc.chess.game.architecture.model;

import java.util.List;

public record GameReport(List<Move> moves, GameStatus status) {
}
