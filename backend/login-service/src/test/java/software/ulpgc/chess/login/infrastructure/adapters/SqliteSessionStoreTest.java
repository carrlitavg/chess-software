package software.ulpgc.chess.login.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class SqliteSessionStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_session_it_saved() {
        SqliteSessionStore store = new SqliteSessionStore(folder.resolve("test.db"));
        Session session = new Session("session1", "user1", System.currentTimeMillis());
        store.save(session);
        assertEquals(session, store.load("session1"));
    }

    @Test
    void loading_a_session_that_does_not_exist_should_fail() {
        SqliteSessionStore store = new SqliteSessionStore(folder.resolve("test.db"));
        assertThrows(SessionNotFoundException.class, () -> store.load("missing"));
    }

    @Test
    void a_deleted_session_should_not_be_found() {
        SqliteSessionStore store = new SqliteSessionStore(folder.resolve("test.db"));
        store.save(new Session("session1", "user1", System.currentTimeMillis()));
        store.delete("session1");
        assertThrows(SessionNotFoundException.class, () -> store.load("session1"));
    }
}
