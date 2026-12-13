package software.ulpgc.chess.game.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.model.Position;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class CastlingRuleTest {
    private final Rule rule = new CastlingRule();

    @Test
    void king_should_castle_when_the_way_is_free() {
        assertTrue(rule.check(readyToCastle(), new Move(at("e1"), at("g1"))));
    }

    @Test
    void king_should_not_castle_with_pieces_in_between() {
        assertFalse(rule.check(Position.initial(), new Move(at("e1"), at("g1"))));
    }

    @Test
    void king_should_not_castle_after_moving() {
        Position position = readyToCastle()
                .next(new Move(at("e1"), at("f1"))).next(new Move(at("h7"), at("h6")))
                .next(new Move(at("f1"), at("e1"))).next(new Move(at("h6"), at("h5")));
        assertFalse(rule.check(position, new Move(at("e1"), at("g1"))));
    }

    @Test
    void king_should_not_castle_through_a_threatened_square() {
        Position position = Position.initial()
                .next(new Move(at("e2"), at("e4"))).next(new Move(at("b7"), at("b6")))
                .next(new Move(at("g1"), at("f3"))).next(new Move(at("c8"), at("a6")))
                .next(new Move(at("g2"), at("g3"))).next(new Move(at("h7"), at("h6")))
                .next(new Move(at("f1"), at("g2"))).next(new Move(at("h6"), at("h5")));
        assertFalse(rule.check(position, new Move(at("e1"), at("g1"))));
    }

    @Test
    void should_not_apply_to_normal_moves() {
        assertTrue(rule.check(Position.initial(), new Move(at("e2"), at("e4"))));
    }

    private Position readyToCastle() {
        return Position.initial()
                .next(new Move(at("e2"), at("e4"))).next(new Move(at("a7"), at("a6")))
                .next(new Move(at("g1"), at("f3"))).next(new Move(at("a6"), at("a5")))
                .next(new Move(at("f1"), at("c4"))).next(new Move(at("a5"), at("a4")));
    }
}
