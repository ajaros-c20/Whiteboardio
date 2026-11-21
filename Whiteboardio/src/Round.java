public class Round {

    private int roundNumber;
    private int duration;
    private int timeRemaining;
    private Player winner;
    private boolean roundFinished;

    public Round(int roundNumber, int duration, int timeRemaining, Player winner, boolean roundFinished) {
        this.roundNumber = roundNumber;
        this.duration = duration;
        this.timeRemaining = timeRemaining;
        this.winner = winner;
        this.roundFinished = roundFinished;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public void setRoundNumber(int roundNumber) {
        this.roundNumber = roundNumber;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getTimeRemaining() {
        return timeRemaining;
    }

    public void setTimeRemaining(int timeRemaining) {
        this.timeRemaining = timeRemaining;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public boolean isRoundFinished() {
        return roundFinished;
    }

    public void setRoundFinished(boolean roundFinished) {
        this.roundFinished = roundFinished;
    }

    public void startRound(){

    }

    public void endRound(){

    }

    public void updateTimer(){

    }

    public void calculateScores(){

    }



}
