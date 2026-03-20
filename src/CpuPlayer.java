
public class CpuPlayer {
    private String[] normalChoices = {"Rock","Paper","Scissors"};
    private String[] extremeChoices = {"Rock","Paper","Scissors","Lizard","Spock"};

    public String getChoice(boolean isExtremeMode){
        int choice;
        if (isExtremeMode){
            choice = (int)(Math.random() * 5);
            return extremeChoices[choice];
        }else choice = (int)(Math.random() * 3);
        return normalChoices[choice];
    }

}
