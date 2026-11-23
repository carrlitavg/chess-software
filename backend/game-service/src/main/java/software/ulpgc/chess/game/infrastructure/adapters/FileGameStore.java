package software.ulpgc.chess.game.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.game.architecture.domain.GameNotFoundException;
import software.ulpgc.chess.game.architecture.model.Game;
import software.ulpgc.chess.game.architecture.ports.GameStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileGameStore implements GameStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileGameStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(String id, Game game) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(id), gson.toJson(game));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Game load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new GameNotFoundException("Game not found: " + id);
        }
        return read(fileOf(id));
    }

    private Game read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Game.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
