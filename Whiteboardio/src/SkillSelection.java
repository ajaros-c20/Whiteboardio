import java.util.ArrayList;

public class SkillSelection {

    private ArrayList<UpgradeCard> availableCards;
    private int selectionTime;
    private UpgradeCard selectedCard;
    private boolean SelectionComplete;

    public SkillSelection(ArrayList<UpgradeCard> availableCards, int selectionTime, UpgradeCard selectedCard, boolean selectionComplete) {
        this.availableCards = availableCards;
        this.selectionTime = selectionTime;
        this.selectedCard = selectedCard;
        SelectionComplete = selectionComplete;
    }

    public ArrayList<UpgradeCard> getAvailableCards() {
        return availableCards;
    }

    public void setAvailableCards(ArrayList<UpgradeCard> availableCards) {
        this.availableCards = availableCards;
    }

    public int getSelectionTime() {
        return selectionTime;
    }

    public void setSelectionTime(int selectionTime) {
        this.selectionTime = selectionTime;
    }

    public UpgradeCard getSelectedCard() {
        return selectedCard;
    }

    public void setSelectedCard(UpgradeCard selectedCard) {
        this.selectedCard = selectedCard;
    }

    public boolean isSelectionComplete() {
        return SelectionComplete;
    }

    public void setSelectionComplete(boolean selectionComplete) {
        SelectionComplete = selectionComplete;
    }

    public void generateCards(){

    }

    public void selectCard(UpgradeCard card){

    }

    public void updateTimer(){

    }

    public void finishSelection(){

    }

}
