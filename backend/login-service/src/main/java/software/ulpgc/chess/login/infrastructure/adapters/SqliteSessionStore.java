package software.ulpgc.chess.login.infrastructure.adapters;

import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteSessionStore implements SessionStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS sessions (id TEXT PRIMARY KEY, user_id TEXT NOT NULL, last_access INTEGER NOT NULL)";
    private static final String SAVE = "INSERT OR REPLACE INTO sessions (id, user_id, last_access) VALUES (?, ?, ?)";
    private static final String LOAD = "SELECT * FROM sessions WHERE id = ?";
    private static final String DELETE = "DELETE FROM sessions WHERE id = ?";
    private final String url;

    public SqliteSessionStore(Path file) {
        this.url = "jdbc:sqlite:" + file;
        update(CREATE);
    }

    @Override
    public void save(Session session) {
        update(SAVE, session.id(), session.userId(), session.lastAccess());
    }

    @Override
    public Session load(String id) {
        List<Session> sessions = query(LOAD, id);
        if (sessions.isEmpty()) {
            throw new SessionNotFoundException("Session not found: " + id);
        }
        return sessions.getFirst();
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

    private List<Session> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return sessionsFrom(statement.executeQuery());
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

    private List<Session> sessionsFrom(ResultSet rows) throws SQLException {
        List<Session> sessions = new ArrayList<>();
        while (rows.next()) {
            sessions.add(sessionFrom(rows));
        }
        return sessions;
    }

    private Session sessionFrom(ResultSet row) throws SQLException {
        return new Session(row.getString("id"), row.getString("user_id"), row.getLong("last_access"));
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
