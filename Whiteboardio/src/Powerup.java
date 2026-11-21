public class Powerup {

    private int powerupID;
    private PowerupType type;
    private int x;
    private int y;
    private int duration;
    private double multiplier;
    private boolean stored;

    public Powerup(int powerupID, PowerupType type, int x, int y, int duration, double multiplier, boolean stored) {
        this.powerupID = powerupID;
        this.type = type;
        this.x = x;
        this.y = y;
        this.duration = duration;
        this.multiplier = multiplier;
        this.stored = stored;
    }

    public int getPowerupID() {
        return powerupID;
    }

    public void setPowerupID(int powerupID) {
        this.powerupID = powerupID;
    }

    public PowerupType getType() {
        return type;
    }

    public void setType(PowerupType type) {
        this.type = type;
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

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(double multiplier) {
        this.multiplier = multiplier;
    }

    public boolean isStored() {
        return stored;
    }

    public void setStored(boolean stored) {
        this.stored = stored;
    }

    public void activate(Player player){

    }

    public void deactivate(Player player){

    }

    enum PowerupType{

    }
}
