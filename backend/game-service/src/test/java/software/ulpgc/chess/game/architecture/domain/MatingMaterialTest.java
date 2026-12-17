package software.ulpgc.chess.game.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.Board;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Color.White;
import static software.ulpgc.chess.game.architecture.model.Piece.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

class MatingMaterialTest {
    private final MatingMaterial material = new MatingMaterial();

    @Test
    void the_initial_board_has_sufficient_material() {
        assertTrue(material.isSufficient(Board.initial(), White));
    }

    @Test
    void a_lonely_king_has_insufficient_material() {
        Board board = Board.empty().with(at("e1"), WhiteKing).with(at("e8"), BlackKing).with(at("a8"), BlackQueen);
        assertFalse(material.isSufficient(board, White));
    }

    @Test
    void king_and_one_knight_have_insufficient_material() {
        Board board = Board.empty().with(at("e1"), WhiteKing).with(at("b1"), WhiteKnight).with(at("e8"), BlackKing);
        assertFalse(material.isSufficient(board, White));
    }

    @Test
    void king_and_two_bishops_have_sufficient_material() {
        Board board = Board.empty().with(at("e1"), WhiteKing).with(at("c1"), WhiteBishop).with(at("f1"), WhiteBishop).with(at("e8"), BlackKing);
        assertTrue(material.isSufficient(board, White));
    }

    @Test
    void king_and_one_pawn_have_sufficient_material() {
        Board board = Board.empty().with(at("e1"), WhiteKing).with(at("a2"), WhitePawn).with(at("e8"), BlackKing);
        assertTrue(material.isSufficient(board, White));
    }
}
