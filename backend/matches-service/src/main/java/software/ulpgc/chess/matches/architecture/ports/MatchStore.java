package software.ulpgc.chess.matches.architecture.ports;

import software.ulpgc.chess.matches.architecture.model.Match;

import java.util.List;

public interface MatchStore {
    void save(Match match);
    Match load(String id);
    List<Match> loadAll();
    void delete(String id);
}
