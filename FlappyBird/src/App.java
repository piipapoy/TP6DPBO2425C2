import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360, 640);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        // frame.setVisible(true);

        Logic logika = new Logic(); // instansiasi logic
        // instansiasi objek view bisa berkomunikasi dengan logic
        View tampilan = new View(logika);
        // begitu pula kebalikannya
        logika.setView(tampilan);

        frame.setLayout(new BorderLayout());
        frame.add(logika.getScoreLabel(), BorderLayout.NORTH);
        frame.add(tampilan, BorderLayout.CENTER);

        tampilan.requestFocus();

        // frame.add(tampilan);
        frame.pack();
        frame.setVisible(true);
    }
}