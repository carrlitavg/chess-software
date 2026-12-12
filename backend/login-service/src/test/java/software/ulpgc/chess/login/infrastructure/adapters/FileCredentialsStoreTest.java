package software.ulpgc.chess.login.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.model.Credentials;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileCredentialsStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_read_the_credentials_of_a_user_saved_by_user_service() throws IOException {
        Files.writeString(folder.resolve("user1.json"),
                "{\"id\":\"user1\",\"username\":\"carlita\",\"name\":\"Carla\",\"gender\":\"FEMALE\",\"age\":20,\"photo\":\"https://photo.png\",\"password\":\"1234\",\"playerId\":\"player1\"}");
        FileCredentialsStore store = new FileCredentialsStore(folder);
        assertEquals(List.of(new Credentials("user1", "carlita", "1234")), store.loadAll());
    }

    @Test
    void without_users_should_be_empty() {
        FileCredentialsStore store = new FileCredentialsStore(folder.resolve("empty"));
        assertEquals(List.of(), store.loadAll());
    }
}
