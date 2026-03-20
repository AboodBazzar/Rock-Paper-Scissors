import javax.swing.*;
import java.awt.*;

public class GameGui extends JFrame {
    private Game game;
    JLabel resultLabel;
    JLabel iconLabel;
    public GameGui() {
        String name = JOptionPane.showInputDialog("Enter your name:");
        resultLabel = new JLabel("Make your move! | Streak: 0");
        iconLabel = new JLabel();
        game = new Game(name);
        setTitle("Rock Paper Scissors");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel buttonPanel = new JPanel();
        ImageIcon rawRock = new ImageIcon("resources/rock.png"); // that is for the buttons
        Image scaledRock = rawRock.getImage().getScaledInstance(60,53,Image.SCALE_SMOOTH);
        ImageIcon rockIcon = new ImageIcon(scaledRock);
        JButton rockButton = new JButton(rockIcon);
        rockButton.addActionListener(e -> {
            String result = game.getResult("Rock");
            ImageIcon rockRaw = new ImageIcon("resources/" + game.getLastCpuChoice() + ".png"); // this is for the AI's pic
            Image rockScaled = rockRaw.getImage().getScaledInstance(100,100,Image.SCALE_SMOOTH);
            ImageIcon iconRock = new ImageIcon(rockScaled);
            iconLabel.setIcon(iconRock);
            resultLabel.setText(result + " | Streak: " + game.getStreak());
        });
        buttonPanel.add(rockButton);
        ImageIcon rawPaper = new ImageIcon("resources/paper.png");
        Image scaledPaper = rawPaper.getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH);
        ImageIcon paperIcon = new ImageIcon(scaledPaper);
        JButton paperButton = new JButton(paperIcon);
        paperButton.addActionListener(e -> {
            String result = game.getResult("Paper");
            ImageIcon paperRaw = new ImageIcon("resources/" + game.getLastCpuChoice() + ".png"); // this is for the AI's pic
            Image paperScaled = paperRaw.getImage().getScaledInstance(100,100,Image.SCALE_SMOOTH);
            ImageIcon iconPaper = new ImageIcon(paperScaled);
            iconLabel.setIcon(iconPaper);
            resultLabel.setText(result + " | Streak: " + game.getStreak());
        });
        buttonPanel.add(paperButton);
        ImageIcon rawScissors = new ImageIcon("resources/scissors.png");
        Image scaledScissors = rawScissors.getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH);
        ImageIcon scissorsIcon = new ImageIcon(scaledScissors);
        JButton scissorsButton = new JButton(scissorsIcon);
        scissorsButton.addActionListener(e -> {
            String result = game.getResult("Scissors");
            ImageIcon scissorsRaw = new ImageIcon("resources/" + game.getLastCpuChoice() + ".png"); // this is for the AI's pic
            Image rockScaled = scissorsRaw.getImage().getScaledInstance(100,100,Image.SCALE_SMOOTH);
            ImageIcon iconScissors = new ImageIcon(rockScaled);
            iconLabel.setIcon(iconScissors);
            resultLabel.setText(result + " | Streak: " + game.getStreak());
        });
        buttonPanel.add(scissorsButton);
        add(buttonPanel,BorderLayout.SOUTH);
        JPanel resultPanel = new JPanel();
        resultPanel.add(resultLabel);
        resultPanel.add(iconLabel,BorderLayout.CENTER);
        add(resultPanel,BorderLayout.NORTH);
        setVisible(true);
    }
}
