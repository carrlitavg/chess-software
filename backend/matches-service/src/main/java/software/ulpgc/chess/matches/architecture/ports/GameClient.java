package software.ulpgc.chess.matches.architecture.ports;

public interface GameClient {
    String create();
    String move(String gameId, String from, String to);
    boolean hasMatingMaterial(String gameId, String color);
}
