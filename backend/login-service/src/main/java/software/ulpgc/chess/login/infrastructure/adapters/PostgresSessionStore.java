package software.ulpgc.chess.login.infrastructure.adapters;

import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresSessionStore implements SessionStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS sessions (id TEXT PRIMARY KEY, user_id TEXT NOT NULL, last_access BIGINT NOT NULL)";
    private static final String SAVE = "INSERT INTO sessions (id, user_id, last_access) VALUES (?, ?, ?) ON CONFLICT (id) DO UPDATE SET user_id = EXCLUDED.user_id, last_access = EXCLUDED.last_access";
    private static final String LOAD = "SELECT * FROM sessions WHERE id = ?";
    private static final String DELETE = "DELETE FROM sessions WHERE id = ?";
    private final String url;

    public PostgresSessionStore(String url) {
        this.url = url;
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
