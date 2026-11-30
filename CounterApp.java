import javax.swing.*;
import java.awt.*;

public class CounterApp {
    private static int count = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Counter Application");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 150);
            frame.setLayout(new BorderLayout(10, 10));

            JLabel countLabel = new JLabel("0", SwingConstants.CENTER);
            countLabel.setFont(new Font("Arial", Font.BOLD, 32));

            JButton decreaseButton = new JButton("- Decrease");
            JButton increaseButton = new JButton("+ Increase");

            decreaseButton.addActionListener(e -> {
                count--;
                countLabel.setText(String.valueOf(count));
            });

            increaseButton.addActionListener(e -> {
                count++;
                countLabel.setText(String.valueOf(count));
            });

            JPanel buttonPanel = new JPanel(new FlowLayout());
            buttonPanel.add(decreaseButton);
            buttonPanel.add(increaseButton);

            frame.add(countLabel, BorderLayout.CENTER);
            frame.add(buttonPanel, BorderLayout.SOUTH);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}