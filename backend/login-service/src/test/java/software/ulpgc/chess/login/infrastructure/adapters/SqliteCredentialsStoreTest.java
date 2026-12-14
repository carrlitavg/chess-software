package software.ulpgc.chess.login.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.model.Credentials;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SqliteCredentialsStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_read_the_credentials_of_a_user_saved_by_user_service() throws SQLException {
        execute("CREATE TABLE users (id TEXT PRIMARY KEY, username TEXT NOT NULL, name TEXT, gender TEXT, age INTEGER, photo TEXT, password TEXT NOT NULL, player_id TEXT NOT NULL)");
        execute("INSERT INTO users VALUES ('user1', 'carlita', 'Carla', 'FEMALE', 20, 'https://photo.png', '1234', 'player1')");
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("user.db"));
        assertEquals(List.of(new Credentials("user1", "carlita", "1234")), store.loadAll());
    }

    @Test
    void without_users_should_be_empty() throws SQLException {
        execute("CREATE TABLE users (id TEXT PRIMARY KEY, username TEXT NOT NULL, name TEXT, gender TEXT, age INTEGER, photo TEXT, password TEXT NOT NULL, player_id TEXT NOT NULL)");
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("user.db"));
        assertEquals(List.of(), store.loadAll());
    }

    private void execute(String sql) throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + folder.resolve("user.db"));
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }
}
