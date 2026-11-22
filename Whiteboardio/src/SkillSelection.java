import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SkillSelection implements Serializable {

    private ArrayList<UpgradeCard> availableCards;
    private int selectionTime;
    private UpgradeCard selectedCard;
    private boolean selectionComplete;

    public SkillSelection(ArrayList<UpgradeCard> availableCards, int selectionTime, UpgradeCard selectedCard, boolean selectionComplete) {
        if (availableCards != null){
            this.availableCards = availableCards;

        } else{
            this.availableCards = new ArrayList<>();
        }

        if (selectionTime > 0) {
            this.selectionTime = selectionTime;
        } else{
            this.selectionTime = 30;
        }

        this.selectedCard = selectedCard;
        this.selectionComplete = selectionComplete;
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
        return selectionComplete;
    }

    public void setSelectionComplete(boolean selectionComplete) {
        this.selectionComplete = selectionComplete;
    }

    public void generateCards(){
        if (availableCards == null){
            availableCards = new ArrayList<>();
        }

        availableCards.clear();
        this.selectionComplete = false;
        this.selectionTime = 30;
        List<UpgradeCard> skillPool = new ArrayList<>();
        skillPool.add(new UpgradeCard());
        skillPool.add(new UpgradeCard());
        skillPool.add(new UpgradeCard());

        Collections.shuffle(skillPool);
        int numOfCards = Math.min(3, skillPool.size());
        for (int i = 0; i < numOfCards; i ++){
            availableCards.add(skillPool.get(i));
        }


    }

    public void selectCard(UpgradeCard card){
        if (card == null || selectionComplete){
            return;
        }
        if (availableCards != null && availableCards.contains(card)){
            this.selectedCard = card;
            if (card.getSkill() != null){
                card.getSkill().upgrade();
            }
            finishSelection();
        }

    }

    public void updateTimer(){
        if (selectionComplete){
            return;
        }
        if (selectionTime > 0){
            selectionTime --;
        }
        if (selectionTime <= 0){
            selectionTime= 0;
            finishSelection();
        }

    }

    public void finishSelection(){
        this.selectionComplete = true;

    }

}
