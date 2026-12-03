package software.ulpgc.chess.player.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.player.architecture.domain.PlayerNotFoundException;
import software.ulpgc.chess.player.architecture.model.Player;
import software.ulpgc.chess.player.architecture.ports.PlayerStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FilePlayerStore implements PlayerStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FilePlayerStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(Player player) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(player.id()), gson.toJson(player));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Player load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new PlayerNotFoundException("Player not found: " + id);
        }
        return read(fileOf(id));
    }

    private Player read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Player.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
