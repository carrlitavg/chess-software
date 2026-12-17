package software.ulpgc.chess.matches.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.clock.architecture.model.ClockMode;
import software.ulpgc.chess.clock.architecture.model.ClockState;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class PostgresMatchStore implements MatchStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS matches (id TEXT PRIMARY KEY, white_id TEXT NOT NULL, black_id TEXT, " +
            "game_id TEXT, clock_mode TEXT NOT NULL, clock TEXT, winner_id TEXT, turn_id TEXT, opened_at TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO matches (id, white_id, black_id, game_id, clock_mode, clock, winner_id, turn_id, opened_at) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) " +
            "ON CONFLICT (id) DO UPDATE SET white_id = EXCLUDED.white_id, black_id = EXCLUDED.black_id, game_id = EXCLUDED.game_id, clock_mode = EXCLUDED.clock_mode, " +
            "clock = EXCLUDED.clock, winner_id = EXCLUDED.winner_id, turn_id = EXCLUDED.turn_id, opened_at = EXCLUDED.opened_at";
    private static final String LOAD = "SELECT * FROM matches WHERE id = ?";
    private static final String LOAD_ALL = "SELECT * FROM matches";
    private static final String DELETE = "DELETE FROM matches WHERE id = ?";
    private final String url;
    private final Gson gson = new Gson();

    public PostgresMatchStore(String url) {
        this.url = url;
        update(CREATE);
    }

    @Override
    public void save(Match match) {
        update(SAVE, match.id(), match.whiteId(), match.blackId(), match.gameId(), match.clockMode().name(),
                gson.toJson(match.clock()), match.winnerId(), match.turnId(), match.openedAt().toString());
    }

    @Override
    public Match load(String id) {
        List<Match> matchs = query(LOAD, id);
        if (matchs.isEmpty()) {
            throw new MatchNotFoundException("Match not found: " + id);
        }
        return matchs.getFirst();
    }

    @Override
    public List<Match> loadAll() {
        return query(LOAD_ALL);
    }

    @Override
    public void delete(String id) {
        update(DELETE, id);
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Match> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return matchsFrom(statement.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private PreparedStatement prepare(Connection connection, String sql, Object... values) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(sql);
        for (int i = 0; i < values.length; i++) {
            statement.setObject(i + 1, values[i]);
        }
        return statement;
    }

    private List<Match> matchsFrom(ResultSet rows) throws SQLException {
        List<Match> matchs = new ArrayList<>();
        while (rows.next()) {
            matchs.add(matchFrom(rows));
        }
        return matchs;
    }

    private Match matchFrom(ResultSet row) throws SQLException {
        return new Match(row.getString("id"), row.getString("white_id"), row.getString("black_id"), row.getString("game_id"),
                ClockMode.valueOf(row.getString("clock_mode")), gson.fromJson(row.getString("clock"), ClockState.class),
                row.getString("winner_id"), row.getString("turn_id"), Instant.parse(row.getString("opened_at")));
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
