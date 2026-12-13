package software.ulpgc.chess.game.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PromotionTest {
    @Test
    void promotion_should_give_the_piece_of_each_color() {
        assertEquals(Piece.WhiteQueen, Promotion.Queen.pieceOf(Color.White));
        assertEquals(Piece.BlackKnight, Promotion.Knight.pieceOf(Color.Black));
    }
}
