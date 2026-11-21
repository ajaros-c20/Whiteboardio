import java.awt.*;
import java.util.ArrayList;

public class Lobby {

    private ArrayList<Player> players;
    private GameSettings settings;
    private Player host;

    public Lobby(ArrayList<Player> players, GameSettings settings, Player host) {
        this.players = players;
        this.settings = settings;
        this.host = host;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public GameSettings getSettings() {
        return settings;
    }

    public void setSettings(GameSettings settings) {
        this.settings = settings;
    }

    public Player getHost() {
        return host;
    }

    public void setHost(Player host) {
        this.host = host;
    }

    public void addPlayer(Player player){

    }

    public void kickPlayer(Player player){

    }

    public boolean validateUsername(String username){

    }

    public Color assignColour(){

    }

    public void startGame(){

    }

}
