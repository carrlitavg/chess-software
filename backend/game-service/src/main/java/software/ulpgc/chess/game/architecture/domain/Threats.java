package software.ulpgc.chess.game.architecture.domain;

import software.ulpgc.chess.game.architecture.model.*;

import static software.ulpgc.chess.game.architecture.model.Color.White;

public class Threats {
    public boolean isThreatened(Board board, Square square, Color by) {
        return board.pieces().keySet().stream()
                .filter(from -> board.pieceAt(from).color() == by && !from.equals(square))
                .anyMatch(from -> attacks(board, new Move(from, square)));
    }

    private boolean attacks(Board board, Move move) {
        Piece piece = board.pieceAt(move.from());
        if (piece.isPawn()) {
            return move.fileDistance() == 1 && move.rankShift() == forwardOf(piece.color());
        } else if (piece.isKnight()) {
            return move.fileDistance() * move.rankDistance() == 2;
        } else if (piece.isKing()) {
            return move.fileDistance() <= 1 && move.rankDistance() <= 1;
        } else {
            return slides(piece, move) && board.isPathClear(move.from(), move.to());
        }
    }

    private boolean slides(Piece piece, Move move) {
        if (piece.isRook()) {
            return move.isStraight();
        } else if (piece.isBishop()) {
            return move.isDiagonal();
        } else {
            return move.isStraight() || move.isDiagonal();
        }
    }

    private int forwardOf(Color color) {
        if (color == White) {
            return 1;
        } else {
            return -1;
        }
    }
}
