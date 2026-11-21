import java.util.ArrayList;

public class Game {

    private ArrayList<Player> player;
    private GameMap gameMap;
    private ArrayList<Round> rounds;
    private GameSettings settings;
    private int currentRound;
    private boolean gameRunning;

    public Game(ArrayList<Player> player, GameMap gameMap, ArrayList<Round> rounds, GameSettings settings, int currentRound, boolean gameRunning) {
        this.player = player;
        this.gameMap = gameMap;
        this.rounds = rounds;
        this.settings = settings;
        this.currentRound = currentRound;
        this.gameRunning = gameRunning;
    }


    public ArrayList<Player> getPlayer() {
        return player;
    }

    public void setPlayer(ArrayList<Player> player) {
        this.player = player;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public void setGameMap(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public ArrayList<Round> getRounds() {
        return rounds;
    }

    public void setRounds(ArrayList<Round> rounds) {
        this.rounds = rounds;
    }

    public GameSettings getSettings() {
        return settings;
    }

    public void setSettings(GameSettings settings) {
        this.settings = settings;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public void setCurrentRound(int currentRound) {
        this.currentRound = currentRound;
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        this.gameRunning = gameRunning;
    }

    public void startGame(){

    }

    public void endGame(){

    }

    public void startNextRound(){

    }

    public Player calculateWinner(){


    }

    public void updateGame(){

    }





}
