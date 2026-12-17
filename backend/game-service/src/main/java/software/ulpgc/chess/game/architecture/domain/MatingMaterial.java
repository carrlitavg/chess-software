package software.ulpgc.chess.game.architecture.domain;

import software.ulpgc.chess.game.architecture.model.Board;
import software.ulpgc.chess.game.architecture.model.Color;
import software.ulpgc.chess.game.architecture.model.Piece;

import java.util.stream.Stream;

public class MatingMaterial {
    public boolean isSufficient(Board board, Color color) {
        return hasMajorPieceOrPawn(board, color) || minorPiecesOf(board, color) >= 2;
    }

    private boolean hasMajorPieceOrPawn(Board board, Color color) {
        return piecesOf(board, color).anyMatch(piece -> piece.isPawn() || piece.isRook() || piece.isQueen());
    }

    private long minorPiecesOf(Board board, Color color) {
        return piecesOf(board, color).filter(piece -> piece.isBishop() || piece.isKnight()).count();
    }

    private Stream<Piece> piecesOf(Board board, Color color) {
        return board.pieces().values().stream().filter(piece -> piece.color() == color);
    }
}
