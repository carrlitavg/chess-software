package software.ulpgc.chess.login.infrastructure.adapters;

import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresCredentialsStore implements CredentialsStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS credentials (id TEXT PRIMARY KEY, username TEXT NOT NULL, password TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO credentials (id, username, password) VALUES (?, ?, ?) ON CONFLICT (id) DO UPDATE SET username = EXCLUDED.username, password = EXCLUDED.password";
    private static final String LOAD = "SELECT * FROM credentials WHERE id = ?";
    private static final String LOAD_ALL = "SELECT * FROM credentials";
    private static final String DELETE = "DELETE FROM credentials WHERE id = ?";
    private final String url;

    public PostgresCredentialsStore(String url) {
        this.url = url;
        update(CREATE);
    }

    @Override
    public void save(Credentials credentials) {
        update(SAVE, credentials.id(), credentials.username(), credentials.password());
    }

    @Override
    public Credentials load(String id) {
        List<Credentials> credentials = query(LOAD, id);
        if (credentials.isEmpty()) {
            throw new CredentialsNotFoundException("Credentials not found: " + id);
        }
        return credentials.getFirst();
    }

    @Override
    public List<Credentials> loadAll() {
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

    private List<Credentials> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return credentialsFrom(statement.executeQuery());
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

    private List<Credentials> credentialsFrom(ResultSet rows) throws SQLException {
        List<Credentials> credentials = new ArrayList<>();
        while (rows.next()) {
            credentials.add(new Credentials(rows.getString("id"), rows.getString("username"), rows.getString("password")));
        }
        return credentials;
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
