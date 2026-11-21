import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;

public class Player implements Serializable {

    private int playerID;
    private String username;
    private Color colour;
    private int x;
    private int y;
    private Direction direction;
    private boolean alive;
    private int score;
    private ArrayList<Point> territory;
    private ArrayList<Point> trail;
    private ArrayList<Skill> skills;
    private ArrayList<Powerup> currentPowerup;
    private ArrayList<Powerup> storedPowerup;

    public Player(int playerID, String username, Color colour, int x, int y, Direction direction, boolean alive, int score, ArrayList<Point> territory, ArrayList<Point> trail, ArrayList<Skill> skills, ArrayList<Powerup> currentPowerup, ArrayList<Powerup> storedPowerup) {
        this.playerID = playerID;
        this.username = username;
        this.colour = colour;
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.alive = alive;
        this.score = score;
        if (territory != null){
            this.territory = territory;
        } else{
            this.territory = new ArrayList<>();
        }
        if (trail != null){
            this.trail = trail;
        } else{
            this.trail = new ArrayList<>();
        }
        if (skills != null){
            this.skills = skills;
        } else{
            this.skills = new ArrayList<>();
        }
        if (currentPowerup != null){
            this.currentPowerup = currentPowerup;
        } else{
            this.currentPowerup = new ArrayList<>();
        }
        if (storedPowerup != null){
            this.storedPowerup = storedPowerup;
        } else{
            this.storedPowerup = new ArrayList<>();
        }
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Color getColour() {
        return colour;
    }

    public void setColour(Color colour) {
        this.colour = colour;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public ArrayList<Point> getTerritory() {
        return territory;
    }

    public void setTerritory(ArrayList<Point> territory) {
        this.territory = territory;
    }

    public ArrayList<Skill> getSkills() {
        return skills;
    }

    public void setSkills(ArrayList<Skill> skills) {
        this.skills = skills;
    }

    public ArrayList<Powerup> getCurrentPowerup() {
        return currentPowerup;
    }

    public void setCurrentPowerup(ArrayList<Powerup> currentPowerup) {
        this.currentPowerup = currentPowerup;
    }

    public ArrayList<Powerup> getStoredPowerup() {
        return storedPowerup;
    }

    public void setStoredPowerup(ArrayList<Powerup> storedPowerup) {
        this.storedPowerup = storedPowerup;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public ArrayList<Point> getTrail() {
        return trail;
    }

    public void setTrail(ArrayList<Point> trail) {
        this.trail = trail;
    }

    public void move(){
        if (direction == null || !alive){
            return;
        }

        switch (direction){
            case EAST -> x += 1;
            case WEST -> x -= 1;
            case NORTH -> y-= 1;
            case SOUTH -> y += 1;
        }

        if (!GameMap.isWithinMap(x,y)){
            eliminate();
            return;
        }

        Point currentPos = new Point(x,y);
        if (GameMap.getTileOwner(x, y) != playerID){
            boolean inTrail = trail.stream().anyMatch(p -> p.x == currentPos.x && p.y == currentPos.y);
            if (!inTrail){
                trail.add(currentPos);
            }

        }


    }

    public void changeDir(Direction direction){
        if (direction == null){
            return;
        }

        if (this.direction == Direction.EAST && direction == Direction.WEST) return;
        if (this.direction == Direction.WEST && direction == Direction.EAST) return;
        if (this.direction == Direction.NORTH && direction == Direction.SOUTH) return;
        if (this.direction == Direction.SOUTH && direction == Direction.NORTH) return;
        this.direction = direction;


    }

    public void eliminate(){
        this.alive = false;
        this.trail.clear();

        for (Point p: getTerritory()){
            if (GameMap.getTileOwner(p.x, p.y) == getPlayerID()){
                GameMap.setTileOwner(p.x, p.y, 0);
            }
        }

    }

    public void collectPowerup(Powerup powerup){
        if (powerup == null){
            return;
        }
        storedPowerup.add(powerup);

    }

    public void upgradeSkill(Skill skill){
        if (skill == null){
            return;
        }
        skills.add(skill);



    }

    public void usePowerup(Powerup powerup){
        if (powerup == null){
            return;
        }

        storedPowerup.remove(powerup);
        currentPowerup.clear();
        currentPowerup.add(powerup);

    }

    enum Direction{
        NORTH, EAST, SOUTH, WEST;
    }

}
