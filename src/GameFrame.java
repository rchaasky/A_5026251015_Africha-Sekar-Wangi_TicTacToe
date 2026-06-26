import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame {
    private Player currentPlayer;
    private PlayerService playerService;
    private GameLogic gameLogic;
    private JButton[] buttons;
    private JLabel lblStatus;

    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic = new GameLogic();

        // GUI layout is already provided.
        // Assume buttons[0] until buttons[8] represent the board cells.
        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblStatus = new JLabel("Your turn (X)");
        add(lblStatus, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        buttons = new JButton[9];

        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new JButton("");
            final int index = i;
            buttons[i].addActionListener(e -> handlePlayerMove(index));
            boardPanel.add(buttons[i]);
        }

        add(boardPanel, BorderLayout.CENTER);
    }

    private void handlePlayerMove(int index) {

        // TODO: Make player move using gameLogic.makeMove(index, 'X')
        if (!gameLogic.makeMove(index, 'X')) {
            return;
        }

        // TODO: Update button text to X
        buttons[index].setText("X");

        // TODO: Check whether player wins
        if (gameLogic.checkWinner('X')) {
            finishGame("WIN");
            return;
        }

        // TODO: Check draw
        if (gameLogic.isDraw()) {
            finishGame("DRAW");
            return;
        }

        // TODO: Generate computer move
        int computerIndex = gameLogic.computerMove();

        // TODO: Update computer button text to O
        buttons[computerIndex].setText("O");

        // TODO: Check whether computer wins
        if (gameLogic.checkWinner('O')) {
            finishGame("LOSE");
            return;
        }

        // TODO: Update database statistics after game ends
        if (gameLogic.isDraw()) {
            finishGame("DRAW");
        }
    }

    private void finishGame(String result) {
        playerService.updateStatistics(currentPlayer, result);

        JOptionPane.showMessageDialog(this, "Game result: " + result);

        MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
        menuFrame.setVisible(true);
        this.dispose();
    }
}