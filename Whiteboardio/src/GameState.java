import java.util.ArrayList;

public class GameState {

    private ArrayList<Player> players;
    private GameMap gameMap;
    private int currentRound;
    private int timeRemaining;
    private boolean gameRunning;

    public GameState(ArrayList<Player> players, GameMap gameMap, int currentRound, int timeRemaining, boolean gameRunning) {
        this.players = players;
        this.gameMap = gameMap;
        this.currentRound = currentRound;
        this.timeRemaining = timeRemaining;
        this.gameRunning = gameRunning;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public void setGameMap(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public void setCurrentRound(int currentRound) {
        this.currentRound = currentRound;
    }

    public int getTimeRemaining() {
        return timeRemaining;
    }

    public void setTimeRemaining(int timeRemaining) {
        this.timeRemaining = timeRemaining;
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        this.gameRunning = gameRunning;
    }


}
