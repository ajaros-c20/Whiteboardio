import java.awt.*;
import java.util.ArrayList;

public class Lobby {

    private static final Color[] COLOUR_OPTIONS = {
            Color.RED,
            Color.GREEN,
            Color.BLUE,
            Color.ORANGE,
            Color.CYAN,
            Color.MAGENTA
    };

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
        if (players == null || player == null){
            return;
        }
        if (!validateUsername(player.getUsername())){
            return;
        }
        if (players.stream().anyMatch(p -> p.getPlayerID() == player.getPlayerID())){
            return;
        }

        if (player.getColour()== null){
            player.setColour(assignColour());
        }
        players.add(player);
        if (host == null){
            host = player;
        }

    }

    public void kickPlayer(Player player){
        if (host != null && host.getPlayerID() == player.getPlayerID()){
            return;
        }
        players.removeIf(p -> p.getPlayerID() == player.getPlayerID());


    }

    public boolean validateUsername(String username){
        if (username == null){
            return false;
        }

        String whiteGone = username.trim();
        if (whiteGone.length() < 3 || whiteGone.length() > 8){
            return false;
        }

        if (players != null){
            for (Player p :players){
                if (p.getUsername() != null && p.getUsername().equalsIgnoreCase(whiteGone)){
                    return false;
                }
            }
        }

        return true;

    }

    public Color assignColour(){
        if (players != null){
            for (Color attempt: COLOUR_OPTIONS){
                boolean used = players.stream().anyMatch(p -> attempt.equals(p.getColour()));
                if (!used){
                    return attempt;
                }
            }
        }

        int indx = players.size() % COLOUR_OPTIONS.length;
        return COLOUR_OPTIONS[indx];

    }

    public void startGame(){
        if (players == null || players.isEmpty()){
            return;
        }

        Game game = new Game(new ArrayList<>(players), null, new ArrayList<>(), settings, 0, false);

    }

}
