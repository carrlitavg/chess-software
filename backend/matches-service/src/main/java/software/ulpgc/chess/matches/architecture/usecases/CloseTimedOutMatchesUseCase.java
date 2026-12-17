package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.clock.architecture.domain.ClockOperator;
import software.ulpgc.chess.clock.architecture.model.ClockSide;
import software.ulpgc.chess.clock.architecture.ports.TimeReader;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class CloseTimedOutMatchesUseCase {
    private final MatchStore store;
    private final GameClient gameClient;
    private final TimeReader timeReader;

    public CloseTimedOutMatchesUseCase(MatchStore store, GameClient gameClient, TimeReader timeReader) {
        this.store = store;
        this.gameClient = gameClient;
        this.timeReader = timeReader;
    }

    public void execute() {
        store.loadAll().stream()
                .filter(this::isTimedOut)
                .forEach(match -> store.save(closed(match)));
    }

    private boolean isTimedOut(Match match) {
        return !match.isWaiting() && !match.isFinished() && clockOf(match).hasFlagFallen(match.clock());
    }

    private Match closed(Match match) {
        if (gameClient.hasMatingMaterial(match.gameId(), rivalColorOf(match))) {
            return match.timeOut();
        } else {
            return match.finish(Match.DRAW);
        }
    }

    private String rivalColorOf(Match match) {
        if (match.clock().turn() == ClockSide.White) {
            return "Black";
        } else {
            return "White";
        }
    }

    private ClockOperator clockOf(Match match) {
        return new ClockOperator(match.clockMode(), timeReader);
    }
}
