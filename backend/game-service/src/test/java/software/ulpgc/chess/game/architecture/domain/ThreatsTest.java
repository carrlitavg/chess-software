package software.ulpgc.chess.game.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.game.architecture.model.Board;
import software.ulpgc.chess.game.architecture.model.Color;

import static org.junit.jupiter.api.Assertions.*;
import static software.ulpgc.chess.game.architecture.model.Square.at;

public class ThreatsTest {
    private final Threats threats = new Threats();

    @Test
    void pawns_should_threaten_diagonally_forward() {
        assertTrue(threats.isThreatened(Board.initial(), at("d3"), Color.White));
        assertFalse(threats.isThreatened(Board.initial(), at("d4"), Color.White));
    }

    @Test
    void knights_should_threaten_in_l() {
        assertTrue(threats.isThreatened(Board.initial(), at("f6"), Color.Black));
    }

    @Test
    void sliding_pieces_should_be_blocked() {
        assertFalse(threats.isThreatened(Board.initial(), at("d5"), Color.White));
        assertTrue(threats.isThreatened(Board.initial().without(at("d2")), at("d5"), Color.White));
    }

    @Test
    void nobody_threatens_the_middle_at_the_start() {
        assertFalse(threats.isThreatened(Board.initial(), at("e4"), Color.Black));
    }
}
