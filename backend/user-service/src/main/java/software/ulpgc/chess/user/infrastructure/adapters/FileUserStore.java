package software.ulpgc.chess.user.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.UserStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileUserStore implements UserStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileUserStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(User user) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(user.id()), gson.toJson(user));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public User load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new UserNotFoundException("User not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public List<User> loadAll() {
        if (!Files.exists(folder)) {
            return List.of();
        }
        return files().stream().map(this::read).toList();
    }

    @Override
    public void delete(String id) {
        try {
            Files.deleteIfExists(fileOf(id));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private List<Path> files() {
        try (Stream<Path> files = Files.list(folder)) {
            return files.toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private User read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), User.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
