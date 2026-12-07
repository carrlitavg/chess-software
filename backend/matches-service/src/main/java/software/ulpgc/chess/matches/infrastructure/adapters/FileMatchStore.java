package software.ulpgc.chess.matches.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.chess.matches.architecture.domain.MatchNotFoundException;
import software.ulpgc.chess.matches.architecture.model.Match;
import software.ulpgc.chess.matches.architecture.ports.MatchStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileMatchStore implements MatchStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileMatchStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(Match match) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(match.id()), gson.toJson(match));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Match load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new MatchNotFoundException("Match not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public List<Match> loadAll() {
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

    private Match read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Match.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
