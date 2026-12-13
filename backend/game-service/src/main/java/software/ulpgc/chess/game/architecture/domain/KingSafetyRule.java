package software.ulpgc.chess.game.architecture.domain;

import software.ulpgc.chess.game.architecture.model.Board;
import software.ulpgc.chess.game.architecture.model.Color;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.model.Position;

public class KingSafetyRule implements Rule {
    private final Threats threats = new Threats();

    @Override
    public boolean check(Position position, Move move) {
        return !isKingThreatened(position.next(move).board(), position.turn());
    }

    private boolean isKingThreatened(Board board, Color color) {
        return threats.isThreatened(board, board.kingOf(color), color.opposite());
    }
}
