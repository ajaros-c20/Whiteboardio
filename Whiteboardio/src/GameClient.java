import java.net.Socket;

public class GameClient {

    private Socket socket;
    private boolean connected;
    private GameState gameState;

    public GameClient(Socket socket, boolean connected, GameState gameState) {
        this.socket = socket;
        this.connected = connected;
        this.gameState = gameState;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public boolean isConnected() {
        return connected;
    }

    public void setConnected(boolean connected) {
        this.connected = connected;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public void connectToServer(String ip, int port){

    }

    public void disconnect(){

    }

    public void sendMessage(NetworkMessage message){

    }

    public void receiveMessage(){

    }

}
