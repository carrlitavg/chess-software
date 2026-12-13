package software.ulpgc.chess.game.architecture.model;

import java.util.HashMap;
import java.util.Map;

import static software.ulpgc.chess.game.architecture.model.Piece.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public record Board(Map<Square, Piece> pieces) {
    public Board {
        pieces = Map.copyOf(pieces);
    }

    public static Board empty() {
        return new Board(Map.of());
    }

    public static Board initial() {
        return new Board(initialMap());
    }

    public Board move(Square from, Square to) {
        return new Board(piecesAfter(from, to));
    }

    public Board play(Move move) {
        if (isCastling(move)) {
            return move(move.from(), move.to()).move(rookFrom(move), rookTo(move));
        } else if (isEnPassant(move)) {
            return move(move.from(), move.to()).without(new Square(move.to().file(), move.from().rank()));
        } else if (isPromotion(move)) {
            return move(move.from(), move.to()).with(move.to(), move.promotion().pieceOf(pieceAt(move.from()).color()));
        } else {
            return move(move.from(), move.to());
        }
    }

    public Board with(Square square, Piece piece) {
        Map<Square, Piece> result = new HashMap<>(pieces);
        result.put(square, piece);
        return new Board(result);
    }

    public Board without(Square square) {
        Map<Square, Piece> result = new HashMap<>(pieces);
        result.remove(square);
        return new Board(result);
    }

    public Square kingOf(Color color) {
        return pieces.keySet().stream()
                .filter(square -> pieceAt(square).isKing() && pieceAt(square).color() == color)
                .findFirst()
                .orElseThrow();
    }

    private boolean isCastling(Move move) {
        return pieceAt(move.from()).isKing() && move.fileDistance() == 2;
    }

    private boolean isEnPassant(Move move) {
        return pieceAt(move.from()).isPawn() && move.fileDistance() == 1 && pieceAt(move.to()) == null;
    }

    private boolean isPromotion(Move move) {
        return pieceAt(move.from()).isPawn() && (move.to().rank() == Rank.R1 || move.to().rank() == Rank.R8);
    }

    private Square rookFrom(Move move) {
        if (move.to().file() == File.G) {
            return new Square(File.H, move.from().rank());
        } else {
            return new Square(File.A, move.from().rank());
        }
    }

    private Square rookTo(Move move) {
        if (move.to().file() == File.G) {
            return new Square(File.F, move.from().rank());
        } else {
            return new Square(File.D, move.from().rank());
        }
    }

    private Map<Square, Piece> piecesAfter(Square from, Square to) {
        Map<Square, Piece> result = new HashMap<>(pieces);
        result.put(to, result.remove(from));
        return result;
    }

    private static Map<Square, Piece> initialMap() {
        return Map.ofEntries(
                Map.entry(at("a1"), WhiteRook),
                Map.entry(at("b1"), WhiteKnight),
                Map.entry(at("c1"), WhiteBishop),
                Map.entry(at("d1"), WhiteQueen),
                Map.entry(at("e1"), WhiteKing),
                Map.entry(at("f1"), WhiteBishop),
                Map.entry(at("g1"), WhiteKnight),
                Map.entry(at("h1"), WhiteRook),
                Map.entry(at("a2"), WhitePawn),
                Map.entry(at("b2"), WhitePawn),
                Map.entry(at("c2"), WhitePawn),
                Map.entry(at("d2"), WhitePawn),
                Map.entry(at("e2"), WhitePawn),
                Map.entry(at("f2"), WhitePawn),
                Map.entry(at("g2"), WhitePawn),
                Map.entry(at("h2"), WhitePawn),
                Map.entry(at("a7"), BlackPawn),
                Map.entry(at("b7"), BlackPawn),
                Map.entry(at("c7"), BlackPawn),
                Map.entry(at("d7"), BlackPawn),
                Map.entry(at("e7"), BlackPawn),
                Map.entry(at("f7"), BlackPawn),
                Map.entry(at("g7"), BlackPawn),
                Map.entry(at("h7"), BlackPawn),
                Map.entry(at("a8"), BlackRook),
                Map.entry(at("b8"), BlackKnight),
                Map.entry(at("c8"), BlackBishop),
                Map.entry(at("d8"), BlackQueen),
                Map.entry(at("e8"), BlackKing),
                Map.entry(at("f8"), BlackBishop),
                Map.entry(at("g8"), BlackKnight),
                Map.entry(at("h8"), BlackRook)
        );
    }

    Piece pieceAt(File file, Rank rank) {
        return pieceAt(new Square(file, rank));
    }

    Piece pieceAt(String square) {
        return pieceAt(at(square));
    }

    public Piece pieceAt(Square square) {
        return pieces.get(square);
    }

    public boolean isPathClear(Square from, Square to) {
        Square next = from.towards(to);
        if (next.equals(to)) {
            return true;
        } else {
            return pieceAt(next) == null && isPathClear(next, to);
        }
    }
}
