import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainMenuFrame extends JFrame {

    private Player currentPlayer;
    private JButton btnStartGame;
    private JButton btnStatistics;
    private JButton btnTopScorers;
    private JButton btnExit;

    public MainMenuFrame(Player player) {

        this.currentPlayer = player;

        // GUI layout is already provided.
        setTitle("Main Menu");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitle = new JLabel("[X] TIC TAC TOE [O]", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel lblWelcome = new JLabel("Welcome, " + player.getUsername(), SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));

        btnStartGame = new JButton("Start Game");
        btnStatistics = new JButton("Statistics");
        btnTopScorers = new JButton("Top Scorers");
        btnExit = new JButton("Exit");

        Dimension buttonSize = new Dimension(180, 35);

        btnStartGame.setPreferredSize(buttonSize);
        btnStatistics.setPreferredSize(buttonSize);
        btnTopScorers.setPreferredSize(buttonSize);
        btnExit.setPreferredSize(buttonSize);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(6, 1, 10, 10));

        menuPanel.add(lblTitle);
        menuPanel.add(lblWelcome);
        menuPanel.add(btnStartGame);
        menuPanel.add(btnStatistics);
        menuPanel.add(btnTopScorers);
        menuPanel.add(btnExit);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(menuPanel);

        add(centerPanel);

        btnStartGame.addActionListener(e -> {
            GameFrame gameFrame = new GameFrame(currentPlayer);
            gameFrame.setVisible(true);
            this.dispose();
        });

        btnStatistics.addActionListener(e -> {
            StatisticsFrame statisticsFrame = new StatisticsFrame(currentPlayer);
            statisticsFrame.setVisible(true);
        });

        btnTopScorers.addActionListener(e -> {
            TopScorersFrame topFrame = new TopScorersFrame();
            topFrame.setVisible(true);
        });

        btnExit.addActionListener(e -> {
            System.exit(0);
        });
    }
}