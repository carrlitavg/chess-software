package software.ulpgc.chess.game.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.*;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class ArbiterTest {
    private final Arbiter arbiter = new Arbiter(List.of(new TurnRule(), new CaptureRule(), new KnightRule(), new KingRule(),
            new RookRule(), new BishopRule(), new QueenRule(), new PawnRule(), new CastlingRule(), new KingSafetyRule()));

    @Test
    void game_should_be_playing_at_the_start() {
        assertEquals(GameStatus.Playing, arbiter.statusOf(Position.initial()));
    }

    @Test
    void attacked_king_should_be_in_check() {
        Position position = Position.initial()
                .next(new Move(at("e2"), at("e4"))).next(new Move(at("f7"), at("f6")))
                .next(new Move(at("d1"), at("h5")));
        assertEquals(GameStatus.Check, arbiter.statusOf(position));
    }

    @Test
    void fools_mate_should_be_checkmate() {
        Position position = Position.initial()
                .next(new Move(at("f2"), at("f3"))).next(new Move(at("e7"), at("e5")))
                .next(new Move(at("g2"), at("g4"))).next(new Move(at("d8"), at("h4")));
        assertEquals(GameStatus.Checkmate, arbiter.statusOf(position));
    }

    @Test
    void king_without_moves_and_not_in_check_should_be_stalemate() {
        Board board = Board.empty()
                .with(at("a8"), Piece.BlackKing)
                .with(at("b6"), Piece.WhiteQueen)
                .with(at("c1"), Piece.WhiteKing);
        assertEquals(GameStatus.Stalemate, arbiter.statusOf(new Position(board, Color.Black, Set.of(), null)));
    }

    @Test
    void arbiter_should_not_allow_moves_that_break_a_rule() {
        assertTrue(arbiter.allows(Position.initial(), new Move(at("e2"), at("e4"))));
        assertFalse(arbiter.allows(Position.initial(), new Move(at("e2"), at("e5"))));
    }
}
