package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FakeMatchStore implements MatchStore {
    private final Map<String, Match> matches = new LinkedHashMap<>();

    @Override
    public void save(Match match) {
        matches.put(match.id(), match);
    }

    @Override
    public Match load(String id) {
        if (!matches.containsKey(id)) {
            throw new MatchNotFoundException("Match not found: " + id);
        }
        return matches.get(id);
    }

    @Override
    public List<Match> loadAll() {
        return new ArrayList<>(matches.values());
    }

    @Override
    public void delete(String id) {
        matches.remove(id);
    }
}
