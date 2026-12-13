package software.ulpgc.chess.game.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.Move;
import software.ulpgc.chess.game.architecture.model.Position;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class KingSafetyRuleTest {
    private final Rule rule = new KingSafetyRule();

    @Test
    void normal_move_should_keep_the_king_safe() {
        assertTrue(rule.check(Position.initial(), new Move(at("e2"), at("e4"))));
    }

    @Test
    void pinned_piece_should_not_move() {
        Position position = Position.initial()
                .next(new Move(at("e2"), at("e4"))).next(new Move(at("d7"), at("d6")))
                .next(new Move(at("f1"), at("b5"))).next(new Move(at("c7"), at("c6")))
                .next(new Move(at("b5"), at("c6"))).next(new Move(at("b8"), at("d7")))
                .next(new Move(at("c6"), at("b5")));
        assertFalse(rule.check(position, new Move(at("d7"), at("f6"))));
        assertTrue(rule.check(position, new Move(at("a7"), at("a6"))));
    }

    @Test
    void in_check_only_moves_that_get_out_of_check_are_allowed() {
        Position position = Position.initial()
                .next(new Move(at("e2"), at("e4"))).next(new Move(at("f7"), at("f6")))
                .next(new Move(at("d1"), at("h5")));
        assertFalse(rule.check(position, new Move(at("a7"), at("a6"))));
        assertTrue(rule.check(position, new Move(at("g7"), at("g6"))));
    }
}
