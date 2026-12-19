package software.ulpgc.chess.chessapp.architecture.model;

import java.util.List;

public record Game(List<Move> moves, String status) {
}
