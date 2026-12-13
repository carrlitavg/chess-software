package software.ulpgc.chess.game.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class PositionTest {
    @Test
    void at_the_start_every_rook_can_castle() {
        assertTrue(Position.initial().canCastleWith(at("a1")));
        assertTrue(Position.initial().canCastleWith(at("h8")));
    }

    @Test
    void moving_the_king_should_lose_both_castlings() {
        Position position = Position.initial().next(new Move(at("e2"), at("e4"))).next(new Move(at("e7"), at("e5")))
                .next(new Move(at("e1"), at("e2")));
        assertFalse(position.canCastleWith(at("a1")));
        assertFalse(position.canCastleWith(at("h1")));
        assertTrue(position.canCastleWith(at("h8")));
    }

    @Test
    void moving_a_rook_should_lose_only_its_castling() {
        Position position = Position.initial().next(new Move(at("h2"), at("h4"))).next(new Move(at("e7"), at("e5")))
                .next(new Move(at("h1"), at("h3")));
        assertFalse(position.canCastleWith(at("h1")));
        assertTrue(position.canCastleWith(at("a1")));
    }

    @Test
    void a_pawn_moving_two_squares_should_leave_an_en_passant_square() {
        assertEquals(at("e3"), Position.initial().next(new Move(at("e2"), at("e4"))).enPassantTarget());
        assertNull(Position.initial().next(new Move(at("e2"), at("e3"))).enPassantTarget());
    }

    @Test
    void turn_should_change_after_each_move() {
        assertEquals(Color.Black, Position.initial().next(new Move(at("e2"), at("e4"))).turn());
    }
}
