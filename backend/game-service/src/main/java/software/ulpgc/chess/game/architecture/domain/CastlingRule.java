package software.ulpgc.chess.game.architecture.domain;

import software.ulpgc.chess.game.architecture.model.*;

public class CastlingRule implements Rule {
    private final Threats threats = new Threats();

    @Override
    public boolean check(Position position, Move move) {
        if (isCastling(position.board(), move)) {
            return position.canCastleWith(rookOf(move)) && isPathFree(position.board(), move) && isSafe(position, move);
        } else {
            return true;
        }
    }

    private boolean isCastling(Board board, Move move) {
        Piece piece = board.pieceAt(move.from());
        return piece != null && piece.isKing() && move.fileDistance() == 2;
    }

    private Square rookOf(Move move) {
        if (move.to().file() == File.G) {
            return new Square(File.H, move.from().rank());
        } else {
            return new Square(File.A, move.from().rank());
        }
    }

    private boolean isPathFree(Board board, Move move) {
        return board.isPathClear(move.from(), rookOf(move));
    }

    private boolean isSafe(Position position, Move move) {
        return !isThreatened(position, move.from()) && !isThreatened(position, move.from().towards(move.to()));
    }

    private boolean isThreatened(Position position, Square square) {
        return threats.isThreatened(position.board(), square, position.turn().opposite());
    }
}
