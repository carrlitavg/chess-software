package software.ulpgc.chess.game.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Piece.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

class BoardTest {
    @Test
    void initial_board_should_have_32_pieces() {
        assertEquals(32, Board.initial().pieces().size());
    }

    @Test
    void initial_board_should_have_the_kings_in_place() {
        assertEquals(WhiteKing, Board.initial().pieceAt("e1"));
        assertEquals(BlackKing, Board.initial().pieceAt("e8"));
    }

    @Test
    void move_should_place_the_piece_in_the_target_square() {
        Board board = Board.initial().move(at("e2"), at("e4"));
        assertEquals(WhitePawn, board.pieceAt("e4"));
        assertNull(board.pieceAt("e2"));
    }

    @Test
    void move_should_capture_the_piece_in_the_target_square() {
        Board board = Board.initial().move(at("d1"), at("d7"));
        assertEquals(WhiteQueen, board.pieceAt("d7"));
        assertEquals(31, board.pieces().size());
    }

    @Test
    void move_should_not_change_the_original_board() {
        Board board = Board.initial();
        board.move(at("e2"), at("e4"));
        assertEquals(Board.initial(), board);
    }

    @Test
    void path_should_be_clear_when_no_pieces_in_between() {
        assertTrue(Board.initial().isPathClear(at("a2"), at("a7")));
        assertTrue(Board.initial().isPathClear(at("e1"), at("e2")));
    }

    @Test
    void path_should_not_be_clear_when_a_piece_is_in_between() {
        assertFalse(Board.initial().isPathClear(at("a1"), at("a8")));
        assertFalse(Board.initial().isPathClear(at("c1"), at("h6")));
    }

    @Test
    void castling_should_also_move_the_rook() {
        Board board = Board.initial().without(at("f1")).without(at("g1")).play(new Move(at("e1"), at("g1")));
        assertEquals(WhiteKing, board.pieceAt(at("g1")));
        assertEquals(WhiteRook, board.pieceAt(at("f1")));
        assertNull(board.pieceAt(at("h1")));
    }

    @Test
    void long_castling_should_move_the_rook_to_d() {
        Board board = Board.initial().without(at("b8")).without(at("c8")).without(at("d8")).play(new Move(at("e8"), at("c8")));
        assertEquals(BlackKing, board.pieceAt(at("c8")));
        assertEquals(BlackRook, board.pieceAt(at("d8")));
    }

    @Test
    void en_passant_should_remove_the_passed_pawn() {
        Board board = Board.initial().move(at("e2"), at("e5")).move(at("d7"), at("d5")).play(new Move(at("e5"), at("d6")));
        assertEquals(WhitePawn, board.pieceAt(at("d6")));
        assertNull(board.pieceAt(at("d5")));
    }

    @Test
    void pawn_reaching_the_last_rank_should_be_promoted() {
        Board board = Board.initial().without(at("a8")).move(at("a2"), at("a7")).play(new Move(at("a7"), at("a8"), Promotion.Knight));
        assertEquals(WhiteKnight, board.pieceAt(at("a8")));
    }

    @Test
    void king_of_each_color_should_be_found() {
        assertEquals(at("e1"), Board.initial().kingOf(Color.White));
        assertEquals(at("e8"), Board.initial().kingOf(Color.Black));
    }

    @Test
    void empty_board_should_be_filled_with_a_fluent_chain() {
        Board board = Board.empty().with(at("e1"), WhiteKing).with(at("e8"), BlackKing);
        assertEquals(WhiteKing, board.pieceAt(at("e1")));
        assertEquals(2, board.pieces().size());
    }
}
