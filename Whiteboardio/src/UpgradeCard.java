public class UpgradeCard {

    private Skill skill;
    private String title;
    private String description;

    public UpgradeCard(Skill skill, String title, String description) {
        this.skill = skill;
        this.title = title;
        this.description = description;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void select(Player player){

    }
}
