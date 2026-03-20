public class Game {
    private Player player;
    private CpuPlayer cpu;
    private boolean isExtreme = false;
    private String lastCpuChoice;

    public Game(String name) {
        this.player = new Player(name);
        this.cpu = new CpuPlayer();
    }
    public void toggleMode(){
        isExtreme = !isExtreme;
    }
    public String getResult(String playerChoice){
        String choice = cpu.getChoice(isExtreme);
        String result = "";
        if (playerChoice.equals("Rock")){
            if (choice.equals("Paper")) {
                result = "AI wins!";
                player.resetStreak();
            }
            else if (choice.equals("Scissors")) {
                result = "You win!";
                player.incrementStreak();
            }
            else if (choice.equals("Rock")) {
                result = "Its a tie";
            }
        }
        if (playerChoice.equals("Scissors")){
            if (choice.equals("Paper")) {
                result = "You win!";
                player.incrementStreak();
            }
            else if (choice.equals("Scissors")) {
                result = "Its a tie!";
            }
            else if (choice.equals("Rock")) {
                result = "AI wins!";
                player.resetStreak();
            }
        }
        if (playerChoice.equals("Paper")){
            if (choice.equals("Paper")) {
                result = "Its a tie!";
            }
            else if (choice.equals("Scissors")) {
                result = "AI wins!";
                player.resetStreak();
            }
            else if (choice.equals("Rock")) {
                player.incrementStreak();
                result = "You win!";
            }
        }
        this.lastCpuChoice = choice;
        return result;
    }

    public String getLastCpuChoice() {
        return lastCpuChoice;
    }

    public int getStreak() {
        return player.getWinStreak();
    }
    public boolean getIsExtreme() {
        return isExtreme;
    }
}
