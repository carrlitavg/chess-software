package software.ulpgc.chess.game.architecture.domain;

import software.ulpgc.chess.game.architecture.model.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Arbiter {
    private final List<Rule> rules;
    private final Threats threats = new Threats();

    public Arbiter(List<Rule> rules) {
        this.rules = rules;
    }

    public boolean allows(Position position, Move move) {
        return new MoveValidator(position, rules).isValid(move);
    }

    public GameReport reportOf(Game game) {
        return new GameReport(game.moves(), statusOf(game.position()));
    }

    public GameStatus statusOf(Position position) {
        if (!hasLegalMoves(position) && isInCheck(position)) {
            return GameStatus.Checkmate;
        } else if (!hasLegalMoves(position)) {
            return GameStatus.Stalemate;
        } else if (isInCheck(position)) {
            return GameStatus.Check;
        } else {
            return GameStatus.Playing;
        }
    }

    private boolean hasLegalMoves(Position position) {
        return position.board().pieces().keySet().stream()
                .flatMap(from -> allSquares().map(to -> new Move(from, to)))
                .anyMatch(move -> allows(position, move));
    }

    private boolean isInCheck(Position position) {
        return threats.isThreatened(position.board(), position.board().kingOf(position.turn()), position.turn().opposite());
    }

    private Stream<Square> allSquares() {
        return Arrays.stream(File.values())
                .flatMap(file -> Arrays.stream(Rank.values()).map(rank -> new Square(file, rank)));
    }
}
