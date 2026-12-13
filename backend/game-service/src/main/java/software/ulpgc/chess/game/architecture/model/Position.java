package software.ulpgc.chess.game.architecture.model;

import java.util.Set;
import java.util.stream.Collectors;

import static software.ulpgc.chess.game.architecture.model.Color.White;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public record Position(Board board, Color turn, Set<Square> castlingRooks, Square enPassant) {
    public Position {
        castlingRooks = Set.copyOf(castlingRooks);
    }

    public static Position initial() {
        return new Position(Board.initial(), White, Set.of(at("a1"), at("h1"), at("a8"), at("h8")), null);
    }

    public Position next(Move move) {
        return new Position(board.play(move), turn.opposite(), castlingRooksAfter(move), enPassantAfter(move));
    }

    public boolean canCastleWith(Square rook) {
        return castlingRooks.contains(rook);
    }

    private Set<Square> castlingRooksAfter(Move move) {
        return castlingRooks.stream()
                .filter(rook -> !isTouchedBy(rook, move))
                .collect(Collectors.toSet());
    }

    private boolean isTouchedBy(Square rook, Move move) {
        return rook.equals(move.from()) || rook.equals(move.to()) || move.from().equals(kingStartOf(rook));
    }

    private Square kingStartOf(Square rook) {
        return new Square(File.E, rook.rank());
    }

    private Square enPassantAfter(Move move) {
        if (board.pieceAt(move.from()).isPawn() && move.rankDistance() == 2) {
            return move.from().towards(move.to());
        } else {
            return null;
        }
    }
}
