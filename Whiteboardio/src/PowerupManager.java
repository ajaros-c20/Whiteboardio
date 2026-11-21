import java.awt.*;
import java.util.ArrayList;

public class PowerupManager {

    private ArrayList<Powerup> powerups;
    private int spawnInterval;
    private int spawnTimer;
    private int maxPowerups;

    public PowerupManager(ArrayList<Powerup> powerups, int spawnInterval, int spawnTimer, int maxPowerups) {
        this.powerups = powerups;
        this.spawnInterval = spawnInterval;
        this.spawnTimer = spawnTimer;
        this.maxPowerups = maxPowerups;
    }

    public ArrayList<Powerup> getPowerups() {
        return powerups;
    }

    public void setPowerups(ArrayList<Powerup> powerups) {
        this.powerups = powerups;
    }

    public int getSpawnInterval() {
        return spawnInterval;
    }

    public void setSpawnInterval(int spawnInterval) {
        this.spawnInterval = spawnInterval;
    }

    public int getSpawnTimer() {
        return spawnTimer;
    }

    public void setSpawnTimer(int spawnTimer) {
        this.spawnTimer = spawnTimer;
    }

    public int getMaxPowerups() {
        return maxPowerups;
    }

    public void setMaxPowerups(int maxPowerups) {
        this.maxPowerups = maxPowerups;
    }

    public void spawnPowerup(){

    }

    public void removePowerup(Powerup powerup){

    }

    public void updatePowerups(){

    }

    public double genMultiplier(Player player){

    }

    public Point getSpawnPos(){

    }

}
