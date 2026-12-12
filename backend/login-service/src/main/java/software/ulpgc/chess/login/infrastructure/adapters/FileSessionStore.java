package software.ulpgc.chess.login.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.architecture.ports.SessionStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileSessionStore implements SessionStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileSessionStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(Session session) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(session.id()), gson.toJson(session));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Session load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new SessionNotFoundException("Session not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public void delete(String id) {
        try {
            Files.deleteIfExists(fileOf(id));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Session read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Session.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
