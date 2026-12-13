package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.infrastructure.adapters.FileSessionStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ViewSessionUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_user_of_the_session() {
        FileSessionStore store = new FileSessionStore(folder);
        store.save(new Session("session1", "user1"));
        assertEquals("user1", new ViewSessionUseCase(store, new FakeCredentialsStore()).execute("session1"));
    }

    @Test
    void viewing_a_session_that_does_not_exist_should_fail() {
        ViewSessionUseCase view = new ViewSessionUseCase(new FileSessionStore(folder), new FakeCredentialsStore());
        assertThrows(SessionNotFoundException.class, () -> view.execute("missing"));
    }

    @Test
    void a_session_of_a_user_that_no_longer_exists_should_fail() {
        FileSessionStore store = new FileSessionStore(folder);
        store.save(new Session("session1", "deletedUser"));
        ViewSessionUseCase view = new ViewSessionUseCase(store, new FakeCredentialsStore());
        assertThrows(SessionNotFoundException.class, () -> view.execute("session1"));
    }
}
