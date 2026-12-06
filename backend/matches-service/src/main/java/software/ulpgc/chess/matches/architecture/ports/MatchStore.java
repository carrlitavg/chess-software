package software.ulpgc.chess.matches.architecture.ports;

import software.ulpgc.chess.matches.architecture.model.Match;

public interface MatchStore {
    void save(Match match);
    Match load(String id);
}
