package software.ulpgc.chess.game.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.ports.GameStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresGameStore implements GameStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS games (id TEXT PRIMARY KEY, moves TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO games (id, moves) VALUES (?, ?) ON CONFLICT (id) DO UPDATE SET moves = EXCLUDED.moves";
    private static final String LOAD = "SELECT * FROM games WHERE id = ?";
    private final String url;
    private final Gson gson = new Gson();

    public PostgresGameStore(String url) {
        this.url = url;
        update(CREATE);
    }

    @Override
    public void save(String id, Game game) {
        update(SAVE, id, gson.toJson(game));
    }

    @Override
    public Game load(String id) {
        List<Game> games = query(LOAD, id);
        if (games.isEmpty()) {
            throw new GameNotFoundException("Game not found: " + id);
        }
        return games.getFirst();
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Game> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return gamesFrom(statement.executeQuery());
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

    private List<Game> gamesFrom(ResultSet rows) throws SQLException {
        List<Game> games = new ArrayList<>();
        while (rows.next()) {
            games.add(gameFrom(rows));
        }
        return games;
    }

    private Game gameFrom(ResultSet row) throws SQLException {
        return gson.fromJson(row.getString("moves"), Game.class);
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
