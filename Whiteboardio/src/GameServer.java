import java.net.ServerSocket;
import java.util.ArrayList;

public class GameServer {

    private int port;
    private ServerSocket serverSocket;
    private ArrayList<ClientHandler> clients;
    private boolean running;
    private Game game;
    private Lobby lobby;

    public GameServer(int port, ServerSocket serverSocket, ArrayList<ClientHandler> clients, boolean running, Game game, Lobby lobby) {
        this.port = port;
        this.serverSocket = serverSocket;
        this.clients = clients;
        this.running = running;
        this.game = game;
        this.lobby = lobby;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public void setServerSocket(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public ArrayList<ClientHandler> getClients() {
        return clients;
    }

    public void setClients(ArrayList<ClientHandler> clients) {
        this.clients = clients;
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobby) {
        this.lobby = lobby;
    }

    public void startServer(){

    }

    public void stopServer(){

    }

    public void acceptConnection(){

    }

    public void broadcastGameState(){

    }

    public void kickPlayer(Player player){

    }
}
