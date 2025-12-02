import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Main {
    private JFrame frame;
    private JTextArea output;
    private JButton rollButton, newGameButton;
    private Random rand = new Random();

    private int point = 0;    // 0 means no point set yet
    private boolean gameOver = false;

    public Main() {
        frame = new JFrame("Craps Game");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color purple = new Color(128,0,128);
        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 16));
        output.setForeground(purple);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);

        rollButton = new JButton("Roll Dice");
        newGameButton = new JButton("New Game");

 

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(120, 180, 200));
        buttonPanel.add(rollButton);
        buttonPanel.add(newGameButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        rollButton.addActionListener(e -> rollDice());
        newGameButton.addActionListener(e -> startGame());

        frame.setVisible(true);
        startGame();
    }

    private void startGame() {
        point = 0;
        gameOver = false;
        output.setText("New Game of Craps!\nClick 'Roll Dice' to start.\n");
        rollButton.setEnabled(true);
    }

    private void rollDice() {
        int die1 = rand.nextInt(6) + 1;
        int die2 = rand.nextInt(6) + 1;
        int sum = die1 + die2;

        output.append("\nYou rolled: " + die1 + " + " + die2 + " = " + sum + "\n");

        if (point == 0) {
            // First roll
            if (sum == 7 || sum == 11) {
                output.append("You win!\n");
                endGame();
            } else if (sum == 2 || sum == 3 || sum == 12) {
                output.append("Craps! You lose.\n");
                endGame();
            } else {
                point = sum;
                output.append("Point is set to " + point + ". Keep rolling!\n");
            }
        } else {
            // Rolling with a point
            if (sum == point) {
                output.append("You hit the point! You win!\n");
                endGame();
            } else if (sum == 7) {
                output.append("You rolled a 7! You lose.\n");
                endGame();
            } else {
                output.append("Keep rolling...\n");
            }
        }
    }

    private void endGame() {
        gameOver = true;
        rollButton.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}