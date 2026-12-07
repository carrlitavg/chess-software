package software.ulpgc.chess.matches.architecture.ports;

public interface GameClient {
    String create();
    void move(String gameId, String from, String to);
}
