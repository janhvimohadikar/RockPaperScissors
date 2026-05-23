import java.awt.Font;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class gameGUI{
    public static void main(String[] args) {

        final int[] playerScore = {0};
        final int[] compScore = {0};
        

        JFrame frame = new JFrame("ROCK PAPER SCISSORS");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Random rand = new Random();
        
        JLabel label = new JLabel("Choose your move:");

        JLabel scoreLabel = new JLabel("Player: 0 Computer: 0");

        JButton rockButton = new JButton("Rock");
        JButton paperButton = new JButton("Paper");
        JButton scissorButton = new JButton("Scissor");

          rockButton.setBounds(250,300,120,100);

          paperButton.setBounds(500,300,120,100);

          scissorButton.setBounds(750,300,120,100);

          label.setBounds(300,100,3000,100);
          label.setFont( new Font("Arial", Font.BOLD, 18));
          label.setHorizontalAlignment(JLabel.LEFT);

          scoreLabel.setBounds(400,500,300,40);
          scoreLabel.setFont( new Font("Arial", Font.BOLD, 20));
          scoreLabel.setHorizontalAlignment(JLabel.CENTER);

         

        rockButton.addActionListener(e -> {
            int player = 0;
            int comp = rand.nextInt(3);
            String compChoice = "";
            if (comp ==0)
            {
                compChoice = "Rock";
            }
            else if (comp ==1)
            {
                compChoice = "Paper";
            }
            else if (comp ==2)
            {
                compChoice = "Scissor";
            }

           if( player == comp)
            {
                label.setText("ITS A TIE!");
            }
            else if((player == 0 && comp == 1) || (player == 1 && comp == 2) || (player == 2 && comp == 0))
            {
                label.setText("CONGRATULATIONS COMPUTER CHOSE " + compChoice + "! YOU WIN!");
                playerScore[0]++;
                scoreLabel.setText("Player: " + playerScore[0] + " Computer: " + compScore[0]);
            }
            else
            {
                label.setText("SORRY COMPUTER CHOSE " + compChoice + "! YOU LOSE!");
                compScore[0]++;
                scoreLabel.setText("Player: " + playerScore[0] + " Computer: " + compScore[0]);
            }
        });

        paperButton.addActionListener(e -> {
            int player = 1;
            int comp = rand.nextInt(3);
            String compChoice = "";
            if (comp ==0)
            {
                compChoice = "Rock";
            }
            else if (comp ==1)
            {
                compChoice = "Paper";
            }
            else if (comp ==2)
            {
                compChoice = "Scissor";
            }

           if( player == comp)
            {
                label.setText("ITS A TIE!");
            }
            else if((player == 0 && comp == 1) || (player == 1 && comp == 2) || (player == 2 && comp == 0))
            {
                  label.setText("CONGRATULATIONS COMPUTER CHOSE " + compChoice + "! YOU WIN!");
                playerScore[0]++;
                scoreLabel.setText("Player: " + playerScore[0] + " Computer: " + compScore[0]);
            }
            else
            {
                label.setText("SORRY COMPUTER CHOSE " + compChoice + "! YOU LOSE!");
                compScore[0]++;
                scoreLabel.setText("Player: " + playerScore[0] + " Computer: " + compScore[0]);
            }
        });

        scissorButton.addActionListener(e -> {
            int player = 2;
            int comp = rand.nextInt(3);
            String compChoice ="";
            if (comp ==0)
            {
                compChoice = "Rock";
            }
            else if (comp ==1)
            {
                compChoice = "Paper";
            }
            else if (comp ==2)
            {
                compChoice = "Scissor";
            }

           if( player == comp)
            {
                label.setText("ITS A TIE!");
            }
            else if((player == 0 && comp == 1) || (player == 1 && comp == 2) || (player == 2 && comp == 0))
            {
                  label.setText("CONGRATULATIONS COMPUTER CHOSE " + compChoice + "! YOU WIN!");
                playerScore[0]++;
                scoreLabel.setText("Player: " + playerScore[0] + " Computer: " + compScore[0]);
            }
            else
            {
                label.setText("SORRY COMPUTER CHOSE " + compChoice + "! YOU LOSE!");
                compScore[0]++;
                scoreLabel.setText("Player: " + playerScore[0] + " Computer: " + compScore[0]);
            }
        });
            


        frame.setLayout(null);
        frame.add(label);
        frame.add(rockButton);
        frame.add(paperButton);
        frame.add(scissorButton);
        frame.add(scoreLabel);
        frame.setSize(1000, 1000);
        
        frame.setVisible(true);
       
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
}
