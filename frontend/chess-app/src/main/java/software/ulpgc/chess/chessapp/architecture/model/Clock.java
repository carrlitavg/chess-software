package software.ulpgc.chess.chessapp.architecture.model;

import java.time.Duration;
import java.time.Instant;

public record Clock(Duration white, Duration black, String turn, Instant turnStart) {
}
