package software.ulpgc.chess.user.infrastructure.adapters;

import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.UserStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresUserStore implements UserStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS users (id TEXT PRIMARY KEY, username TEXT NOT NULL, name TEXT, " +
            "gender TEXT, age INTEGER, photo TEXT, player_id TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO users (id, username, name, gender, age, photo, player_id) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?) " +
            "ON CONFLICT (id) DO UPDATE SET username = EXCLUDED.username, name = EXCLUDED.name, gender = EXCLUDED.gender, " +
            "age = EXCLUDED.age, photo = EXCLUDED.photo, player_id = EXCLUDED.player_id";
    private static final String LOAD = "SELECT * FROM users WHERE id = ?";
    private static final String LOAD_ALL = "SELECT * FROM users";
    private static final String DELETE = "DELETE FROM users WHERE id = ?";
    private final String url;

    public PostgresUserStore(String url) {
        this.url = url;
        update(CREATE);
    }

    @Override
    public void save(User user) {
        update(SAVE, user.id(), user.username(), user.name(), user.gender().name(), user.age(), user.photo(),
                user.playerId());
    }

    @Override
    public User load(String id) {
        List<User> users = query(LOAD, id);
        if (users.isEmpty()) {
            throw new UserNotFoundException("User not found: " + id);
        }
        return users.getFirst();
    }

    @Override
    public List<User> loadAll() {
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

    private List<User> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return usersFrom(statement.executeQuery());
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

    private List<User> usersFrom(ResultSet rows) throws SQLException {
        List<User> users = new ArrayList<>();
        while (rows.next()) {
            users.add(userFrom(rows));
        }
        return users;
    }

    private User userFrom(ResultSet row) throws SQLException {
        return new User(row.getString("id"), row.getString("username"), row.getString("name"),
                Gender.valueOf(row.getString("gender")), row.getInt("age"), row.getString("photo"),
                row.getString("player_id"));
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
