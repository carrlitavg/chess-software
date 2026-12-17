package software.ulpgc.chess.player.infrastructure.adapters;

import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.model.Player;
import software.ulpgc.chess.player.architecture.ports.PlayerStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresPlayerStore implements PlayerStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS players (id TEXT PRIMARY KEY, name TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO players (id, name) VALUES (?, ?) ON CONFLICT (id) DO UPDATE SET name = EXCLUDED.name";
    private static final String LOAD = "SELECT * FROM players WHERE id = ?";
    private final String url;

    public PostgresPlayerStore(String url) {
        this.url = url;
        update(CREATE);
    }

    @Override
    public void save(Player player) {
        update(SAVE, player.id(), player.name());
    }

    @Override
    public Player load(String id) {
        List<Player> players = query(LOAD, id);
        if (players.isEmpty()) {
            throw new PlayerNotFoundException("Player not found: " + id);
        }
        return players.getFirst();
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Player> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return playersFrom(statement.executeQuery());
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

    private List<Player> playersFrom(ResultSet rows) throws SQLException {
        List<Player> players = new ArrayList<>();
        while (rows.next()) {
            players.add(playerFrom(rows));
        }
        return players;
    }

    private Player playerFrom(ResultSet row) throws SQLException {
        return new Player(row.getString("id"), row.getString("name"));
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
