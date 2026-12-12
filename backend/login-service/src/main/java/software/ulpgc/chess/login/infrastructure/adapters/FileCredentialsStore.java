package software.ulpgc.chess.login.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.ports.CredentialsStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileCredentialsStore implements CredentialsStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileCredentialsStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public List<Credentials> loadAll() {
        if (!Files.exists(folder)) {
            return List.of();
        }
        return files().stream().map(this::read).toList();
    }

    private List<Path> files() {
        try (Stream<Path> files = Files.list(folder)) {
            return files.toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Credentials read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Credentials.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
