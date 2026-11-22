import java.io.Serializable;

public class Skill implements Serializable {

    private String name;
    private String description;
    private int level;
    private int maxLevel;

    public Skill(String name, String description, int level, int maxLevel, double upgradeValue) {
        this.name = name;
        this.description = description;
        this.level = level;
        this.maxLevel = maxLevel;
        this.upgradeValue = upgradeValue;
    }

    public double getUpgradeValue() {
        return upgradeValue;
    }

    public void setUpgradeValue(double upgradeValue) {
        this.upgradeValue = upgradeValue;
    }

    public int getMaxLevel() {
        return maxLevel;
    }

    public void setMaxLevel(int maxLevel) {
        this.maxLevel = maxLevel;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private double upgradeValue;

    public void upgrade(){
        if (level < maxLevel){
            level++;
        }

    }

    public double getEffect(){
        return level * upgradeValue;


    }

}
