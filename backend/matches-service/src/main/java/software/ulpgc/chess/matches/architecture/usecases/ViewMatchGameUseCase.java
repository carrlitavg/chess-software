package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchNotStartedException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.GameClient;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

public class ViewMatchGameUseCase {
    private final MatchStore store;
    private final GameClient gameClient;

    public ViewMatchGameUseCase(MatchStore store, GameClient gameClient) {
        this.store = store;
        this.gameClient = gameClient;
    }

    public String execute(String matchId) {
        return gameClient.view(gameIdOf(store.load(matchId)));
    }

    private String gameIdOf(Match match) {
        if (match.isWaiting()) {
            throw new MatchNotStartedException("Match not started: " + match.id());
        }
        return match.gameId();
    }
}
