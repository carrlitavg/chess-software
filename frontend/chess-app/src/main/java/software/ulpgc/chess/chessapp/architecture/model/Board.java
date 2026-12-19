package software.ulpgc.chess.chessapp.architecture.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record Board(Map<String, String> pieces) {
    private static final String WHITE = "♔♕♖♗♘♙";

    public static Board initial() {
        Map<String, String> pieces = new HashMap<>();
        for (char file = 'a'; file <= 'h'; file++) {
            pieces.put(file + "1", String.valueOf("♖♘♗♕♔♗♘♖".charAt(file - 'a')));
            pieces.put(file + "2", "♙");
            pieces.put(file + "7", "♟");
            pieces.put(file + "8", String.valueOf("♜♞♝♛♚♝♞♜".charAt(file - 'a')));
        }
        return new Board(pieces);
    }

    public static Board of(Game game) {
        return game.moves().stream().reduce(initial(), Board::with, (first, second) -> second);
    }

    public String pieceAt(String square) {
        return pieces.get(square);
    }

    public Board with(Move move) {
        Map<String, String> next = new HashMap<>(pieces);
        if (isEnPassant(move)) {
            next.remove(move.to().name().charAt(0) + move.from().name().substring(1));
        }
        if (isCastling(move)) {
            next.put(rookTo(move), next.remove(rookFrom(move)));
        }
        next.put(move.to().name(), pieceAfter(move));
        next.remove(move.from().name());
        return new Board(next);
    }

    private boolean isEnPassant(Move move) {
        return isPawn(pieceAt(move.from().name())) && !move.from().file().equals(move.to().file()) && pieceAt(move.to().name()) == null;
    }

    private boolean isCastling(Move move) {
        return isKing(pieceAt(move.from().name())) && Math.abs(move.to().file().charAt(0) - move.from().file().charAt(0)) == 2;
    }

    private String rookFrom(Move move) {
        if (move.to().name().startsWith("g")) {
            return "h" + move.to().name().substring(1);
        } else {
            return "a" + move.to().name().substring(1);
        }
    }

    private String rookTo(Move move) {
        if (move.to().name().startsWith("g")) {
            return "f" + move.to().name().substring(1);
        } else {
            return "d" + move.to().name().substring(1);
        }
    }

    private String pieceAfter(Move move) {
        if (isPawn(pieceAt(move.from().name())) && (move.to().rank().equals("R8") || move.to().rank().equals("R1"))) {
            return promotionOf(move.promotion(), isWhite(pieceAt(move.from().name())));
        }
        return pieceAt(move.from().name());
    }

    private String promotionOf(String promotion, boolean white) {
        if (white) {
            return String.valueOf("♕♖♗♘".charAt(indexOf(promotion)));
        } else {
            return String.valueOf("♛♜♝♞".charAt(indexOf(promotion)));
        }
    }

    private static int indexOf(String promotion) {
        return List.of("Queen", "Rook", "Bishop", "Knight").indexOf(promotion);
    }

    private static boolean isWhite(String piece) {
        return WHITE.contains(piece);
    }

    private static boolean isPawn(String piece) {
        return "♙".equals(piece) || "♟".equals(piece);
    }

    private static boolean isKing(String piece) {
        return "♔".equals(piece) || "♚".equals(piece);
    }
}
