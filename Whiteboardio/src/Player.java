import java.awt.*;
import java.util.ArrayList;

public class Player {

    private int playerID;
    private String username;
    private Color colour;
    private int x;
    private int y;
    private Direction direction;
    private boolean alive;
    private ArrayList<Point> territory;
    private ArrayList<Skill> skills;
    private ArrayList<Powerup> currentPowerup;
    private ArrayList<Powerup> storedPowerup;

    public Player(int playerID, String username, Color colour, int x, int y, Direction direction, boolean alive, ArrayList<Point> territory, ArrayList<Skill> skills, ArrayList<Powerup> currentPowerup, ArrayList<Powerup> storedPowerup) {
        this.playerID = playerID;
        this.username = username;
        this.colour = colour;
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.alive = alive;
        this.territory = territory;
        this.skills = skills;
        this.currentPowerup = currentPowerup;
        this.storedPowerup = storedPowerup;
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

    public void move(){

    }

    public void changeDir(Direction direction){

    }

    public void eliminate(){

    }

    public void collectPowerup(Powerup powerup){

    }

    public void upgradeSkill(Skill skill){

    }

    public void usePowerup(Powerup powerup){

    }

    enum Direction{
        NORTH, EAST, SOUTH, WEST;
    }

}
