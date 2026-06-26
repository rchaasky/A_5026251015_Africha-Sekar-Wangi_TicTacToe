import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TopScorersFrame extends JFrame {

    private JTable table;
    private PlayerService playerService;

    public TopScorersFrame() {

        setTitle("Top 5 Scorers");
        setSize(500,300);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        playerService = new PlayerService();

        String[] columns = { "Username", "Wins", "Losses", "Draws", "Score"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        // TODO: Get Top 5 players from playerService
        ArrayList<Player> players = playerService.getTopFiveScorers();

        // TODO: Add each player data into the table model
        for (Player p : players) {

            model.addRow(new Object[]{
                    p.getUsername(),
                    p.getWins(),
                    p.getLosses(),
                    p.getDraws(),
                    p.getScore()
            });
        }

        table = new JTable(model);

        javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        ((javax.swing.table.DefaultTableCellRenderer)table.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        add(new JScrollPane(table));
    }
}