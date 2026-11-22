package software.ulpgc.chess.game.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class GameTest {
    @Test
    void empty_game_should_start_at_initial_position() {
        assertEquals(Position.initial(), Game.empty().position());
    }

    @Test
    void adding_a_move_should_not_change_the_original_game() {
        Game game = Game.empty();
        game.add(new Move(at("e2"), at("e4")));
        assertTrue(game.moves().isEmpty());
    }

    @Test
    void position_should_replay_all_moves() {
        Game game = Game.empty()
                .add(new Move(at("e2"), at("e4")))
                .add(new Move(at("e7"), at("e5")));
        Position expected = Position.initial()
                .next(new Move(at("e2"), at("e4")))
                .next(new Move(at("e7"), at("e5")));
        assertEquals(expected, game.position());
    }
}
