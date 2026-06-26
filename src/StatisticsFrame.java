import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class StatisticsFrame extends JFrame {

    private Player player;

    public StatisticsFrame(Player player) {

        this.player = player;

        setTitle("My Statistics");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setLayout(new GridLayout(5, 1, 5, 5));

        int wins = 0;
        int losses = 0;
        int draws = 0;
        int score = 0;

        try {
            Connection conn = DatabaseManager.getConnection();

            String sql = "SELECT wins, losses, draws, score " + "FROM players WHERE id = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, player.getId());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                wins = rs.getInt("wins");
                losses = rs.getInt("losses");
                draws = rs.getInt("draws");
                score = rs.getInt("score");
            }

        } catch (Exception e) {
            System.out.println("Statistics error: " + e.getMessage());
        }

        panel.add(new JLabel("Username : " + player.getUsername()));
        panel.add(new JLabel("Wins : " + wins));
        panel.add(new JLabel("Losses : " + losses));
        panel.add(new JLabel("Draws : " + draws));
        panel.add(new JLabel("Score : " + score));

        add(panel);
    }
}