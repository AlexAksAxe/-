import javax.swing.*;
import java.awt.event.*;

public class task1 {
    private static int scoreMilan = 0;
    private static int scoreMadrid = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Match Results");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,200);

        JButton milan = new JButton("AC Milan");
        JButton madrid = new JButton("Real Madrid");

        JLabel result = new JLabel("Result: 0 X 0");
        JLabel last = new JLabel("Last Scorer: None");
        JLabel winner = new JLabel("Winner: Real Madrid");

        JPanel panel = new JPanel();
        panel.add(milan);
        panel.add(madrid);
        panel.add(result);
        panel.add(last);
        panel.add(winner);

        frame.add(panel);

        milan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                scoreMilan++;
                result.setText("Result: " + scoreMilan + " X " + scoreMadrid);
                last.setText("Last Scorer: AC Milan");
                if (scoreMilan > scoreMadrid) winner.setText("Winner: AC Milan");
                else if (scoreMadrid > scoreMilan) winner.setText("Winner: Real Madrid");
                else winner.setText("Winner: Real Madrid");
            }
        });

        madrid.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                scoreMadrid++;
                result.setText("Result: " + scoreMilan + " X " + scoreMadrid);
                last.setText("Last Scorer: Real Madrid");
                if (scoreMilan > scoreMadrid) winner.setText("Winner: AC Milan");
                else if (scoreMadrid > scoreMilan) winner.setText("Winner: Real Madrid");
                else winner.setText("Winner: Real Madrid");
            }
        });

        frame.setVisible(true);
    }
}
