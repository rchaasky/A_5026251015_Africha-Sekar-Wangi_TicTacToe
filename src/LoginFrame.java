import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private PlayerService playerService;

    public LoginFrame() {

        playerService = new PlayerService();

        // GUI layout is already provided by the lecturer.
        // Students only need to complete the missing logic.

        setTitle("Login");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("[X] TIC TAC TOE [O]", SwingConstants.CENTER);

        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setAlignmentX(CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(10));
        panel.add(lblTitle);
        panel.add(Box.createVerticalStrut(15));

        JLabel lblUser = new JLabel("Username");
        lblUser.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(lblUser);

        txtUsername = new JTextField();
        txtUsername.setMaximumSize(new Dimension(250, 30));
        panel.add(txtUsername);

        panel.add(Box.createVerticalStrut(5));

        JLabel lblPass = new JLabel("Password");
        lblPass.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setMaximumSize(new Dimension(250, 30));
        panel.add(txtPassword);

        panel.add(Box.createVerticalStrut(10));

        btnLogin = new JButton("Login");
        btnLogin.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // TODO: Get username from txtUsername
                String username = txtUsername.getText();

                // TODO: Get password from txtPassword
                String password = new String(txtPassword.getPassword());

                // TODO: Call playerService.login(username, password)
                Player player = playerService.login(username, password);

                // TODO: If login succeeds, open MainMenuFrame
                if (player != null) {

                    JOptionPane.showMessageDialog(null,"Login successful!");

                    MainMenuFrame menuFrame = new MainMenuFrame(player);
                    menuFrame.setVisible(true);

                    dispose();

                // TODO: If login fails, show JOptionPane error message
                } else {
                    JOptionPane.showMessageDialog(null, "Login failed! Wrong username or password.");
                }
            }
        });
    }
}