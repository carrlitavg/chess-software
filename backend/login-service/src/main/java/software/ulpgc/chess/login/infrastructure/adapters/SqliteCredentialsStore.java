package software.ulpgc.chess.login.infrastructure.adapters;

import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;

import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteCredentialsStore implements CredentialsStore {
    private static final String LOAD_ALL = "SELECT id, username, password FROM users";
    private final String url;

    public SqliteCredentialsStore(Path userDatabase) {
        this.url = "jdbc:sqlite:" + userDatabase;
    }

    @Override
    public List<Credentials> loadAll() {
        try (Connection connection = connect(); PreparedStatement statement = connection.prepareStatement(LOAD_ALL)) {
            return credentialsFrom(statement.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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
