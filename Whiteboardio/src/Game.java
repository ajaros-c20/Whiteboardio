import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;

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
        this.rounds.clear();
        this.currentRound = 0;
        this.gameRunning = true;

        for (Player p: player){
            p.setScore(0);
            p.getSkills().clear();
            p.getStoredPowerup().clear();
            p.getCurrentPowerup().clear();

        }

        startNextRound();

    }

    public void endGame(){
        this.gameRunning = false;
        if (!rounds.isEmpty() && currentRound > 0 && currentRound <= rounds.size()){
            Round current = rounds.get(currentRound - 1);
            if (!current.isRoundFinished()){
                current.endRound();
            }
        }

    }

    public void startNextRound(){
        int totalRounds = settings.getNumberOfRounds();
        if (currentRound >= totalRounds){
            endGame();
            return;
        }
        currentRound ++;

        int columns = settings.getMapWidth();
        int rows = GameSettings.getMapHeight();
        this.gameMap = new GameMap(columns, rows, new int[rows][columns]);

        int duration = settings.getRoundDuration();
        Round newR = new Round(currentRound, duration, duration, null, false);
        newR.startRound();
        rounds.add(newR);
        spawnPlayers();

    }

    public Player calculateWinner(){
        return player.stream().max(Comparator.comparingInt(Player::getScore)).orElse(null);


    }

    public void updateGame(){
        if (!gameRunning || rounds.isEmpty() || currentRound<=0 || currentRound > rounds.size()){
            return;
        }

        Round actRound = rounds.get(currentRound -1);
        if (actRound.isRoundFinished()){
            startNextRound();
            return;
        }
        int aliveCount = 0;
        for (Player p : player){
            if (!p.isAlive()){
                continue;
            }

            aliveCount++;
            p.move();
            if (p.isAlive()){
                terrCapture(p);
            }

        }

        if (player.size() > 1 && aliveCount <= 1){
            actRound.endRound();
            startNextRound();
        }





    }

    private void spawnPlayers(){
        int columns = gameMap.getWidth();
        int rows = gameMap.getHeight();
        int numPlayers = Math.max(1, player.size());

        for (int i = 0; i < numPlayers; i++){
            Player p = player.get(i);
            p.setAlive(true);
            p.getTrail().clear();
            p.getTerritory().clear();
            p.getStoredPowerup().clear();
            p.getCurrentPowerup().clear();

            double angle = (Math.PI * 2 * i)/numPlayers;
            int spawnX = Math.max(2, Math.min(columns - 3, (int) (columns/2.0 + Math.cos(angle) * (columns/3.0))));
            int spawnY = Math.max(2, Math.min(rows - 3, (int) (rows/2.0 + Math.sin(angle) * (rows/3.0))));
            p.setX(spawnX);
            p.setY(spawnY);
            p.setDirection(Player.Direction.NORTH);

            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    int tx = spawnX + dx;
                    int ty = spawnY + dy;
                    if (GameMap.isWithinMap(tx, ty)) {
                        GameMap.setTileOwner(tx, ty, p.getPlayerID());
                        p.getTerritory().add(new Point(tx, ty));

                    }
                }
            }


        }
    }

    private void terrCapture(Player p){
        int posOwner = GameMap.getTileOwner(p.getX(), p.getY());
        if (posOwner == p.getPlayerID() && !p.getTrail().isEmpty()){
            for (Point pointInTrail: p.getTrail()){
                int prevOwner = GameMap.getTileOwner(pointInTrail.x, pointInTrail.y);
                if (prevOwner > 0 && prevOwner != p.getPlayerID()){
                    unownTile(prevOwner, pointInTrail);
                }
                GameMap.setTileOwner(pointInTrail.x, pointInTrail.y, p.getPlayerID());
                boolean alrOwned = p.getTerritory().stream().anyMatch(t -> t.x == pointInTrail.x && t.y == pointInTrail.y);
                if (!alrOwned){
                    p.getTerritory().add(new Point(pointInTrail.x, pointInTrail.y));
                }
            }
            p.getTrail().clear();
            if (p.getTerritory().size() > p.getScore()){
                p.setScore(p.getTerritory().size());
            }
        }
    }

    private void unownTile(int ownerID, Point tile){
        for (Player otherP: player){
            if (otherP.getPlayerID() == ownerID){
                otherP.getTerritory().removeIf(pt -> pt.x== tile.x && pt.y == tile.y);
                break;
            }
        }
    }





}
