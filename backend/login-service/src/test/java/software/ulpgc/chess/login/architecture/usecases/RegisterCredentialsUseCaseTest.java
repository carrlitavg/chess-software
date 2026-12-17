package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.login.architecture.domain.CredentialsTakenException;
import software.ulpgc.chess.login.architecture.model.Credentials;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterCredentialsUseCaseTest {
    @Test
    void credentials_should_be_saved_with_the_password_hashed() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        new RegisterCredentialsUseCase(store, new FakePasswordHasher()).execute("user1", "Carlita", "1234");
        assertEquals(new Credentials("user1", "Carlita", "hashed-1234"), store.load("user1"));
    }

    @Test
    void existing_user_id_should_not_overwrite_the_password() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        assertThrows(CredentialsTakenException.class,
                () -> new RegisterCredentialsUseCase(store, new FakePasswordHasher()).execute("user1", "Carlita", "hacked"));
        assertEquals("hashed-1234", store.load("user1").password());
    }

    @Test
    void taken_username_should_be_rejected_without_looking_at_capitals() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        assertThrows(CredentialsTakenException.class,
                () -> new RegisterCredentialsUseCase(store, new FakePasswordHasher()).execute("user2", "CARLITA", "5678"));
    }
}
