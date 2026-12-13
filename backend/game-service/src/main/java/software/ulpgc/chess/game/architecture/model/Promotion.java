package software.ulpgc.chess.game.architecture.model;

public enum Promotion {
    Queen, Rook, Bishop, Knight;

    public Piece pieceOf(Color color) {
        return Piece.valueOf(color.name() + name());
    }
}
