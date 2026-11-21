import java.net.Socket;

public class ClientHandler {

    private Socket socket;
    private Player player;
    private boolean connected;

    public ClientHandler(Socket socket, Player player, boolean connected) {
        this.socket = socket;
        this.player = player;
        this.connected = connected;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public boolean isConnected() {
        return connected;
    }

    public void setConnected(boolean connected) {
        this.connected = connected;
    }

    public void receiveMessage(){

    }

    public void sendMessage(NetworkMessage message){

    }

    public void disconnect(){

    }
}
