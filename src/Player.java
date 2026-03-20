public class Player {
    private String playerName;
    private int winStreak;

    public String getPlayerName() {
        return playerName;
    }

    public Integer getWinStreak() {
        return winStreak;
    }

    public Player(String playerName) {
        this.playerName = playerName;
        winStreak = 0;
    }
    public void incrementStreak(){
         this.winStreak++;
    }
    void resetStreak(){
        this.winStreak = 0;
    }

    @Override
    public String toString() {
        return playerName + " | " + winStreak;
    }
}
