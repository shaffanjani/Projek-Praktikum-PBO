package projeklaundry.view;

import java.awt.*;
import javax.swing.*;
import projeklaundry.UIHelper;

public class Viewdepan extends JFrame {
    // Ubah menjadi private demi Enkapsulasi OOP yang ketat
    private JTextField teksUsername;
    private JPasswordField teksPassword;
    private JButton tombolLogin;
    private JLabel labelStatus;

    public Viewdepan() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Login Admin - Laundry UGM");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panelUtama = new JPanel(new GridBagLayout());
        panelUtama.setBackground(UIHelper.CLR_BG);
        setContentPane(panelUtama);

        JPanel card = UIHelper.buatPanelCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(340, 440));
        card.setBorder(BorderFactory.createEmptyBorder(32, 36, 32, 36));

        JLabel labelIkon = new JLabel("🧺", SwingConstants.CENTER);
        labelIkon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        labelIkon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel labelJudul = new JLabel("LAUNDRY UGM", SwingConstants.CENTER);
        labelJudul.setFont(UIHelper.FONT_TITLE);
        labelJudul.setForeground(UIHelper.CLR_PRIMARY_DRK);
        labelJudul.setAlignmentX(CENTER_ALIGNMENT);

        JLabel labelSub = new JLabel("Selamat datang, Admin!", SwingConstants.CENTER);
        labelSub.setFont(UIHelper.FONT_LABEL);
        labelSub.setForeground(UIHelper.CLR_MUTED);
        labelSub.setAlignmentX(CENTER_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setForeground(UIHelper.CLR_PRIMARY_LT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        JLabel lblUser = UIHelper.buatLabel("Username");
        lblUser.setAlignmentX(LEFT_ALIGNMENT);
        teksUsername = UIHelper.buatTextField();
        teksUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        teksUsername.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblPass = UIHelper.buatLabel("Password");
        lblPass.setAlignmentX(LEFT_ALIGNMENT);
        teksPassword = UIHelper.buatPasswordField();
        teksPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        teksPassword.setAlignmentX(LEFT_ALIGNMENT);

        tombolLogin = UIHelper.buatTombol("LOGIN");
        tombolLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        tombolLogin.setAlignmentX(LEFT_ALIGNMENT);

        labelStatus = new JLabel(" ", SwingConstants.CENTER);
        labelStatus.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        labelStatus.setForeground(UIHelper.CLR_DANGER);
        labelStatus.setAlignmentX(CENTER_ALIGNMENT);

        card.add(labelIkon);
        card.add(Box.createVerticalStrut(8));
        card.add(labelJudul);
        card.add(Box.createVerticalStrut(4));
        card.add(labelSub);
        card.add(Box.createVerticalStrut(16));
        card.add(sep);
        card.add(Box.createVerticalStrut(20));
        card.add(lblUser);
        card.add(Box.createVerticalStrut(4));
        card.add(teksUsername);
        card.add(Box.createVerticalStrut(14));
        card.add(lblPass);
        card.add(Box.createVerticalStrut(4));
        card.add(teksPassword);
        card.add(Box.createVerticalStrut(24));
        card.add(tombolLogin);
        card.add(Box.createVerticalStrut(12));
        card.add(labelStatus);

        panelUtama.add(card);
        pack();
        setSize(420, 500);
        setLocationRelativeTo(null);
    }

    // Encapsulation: Sediakan Getter / Setter untuk digunakan Controller
    public String getUsernameInput() { return teksUsername.getText().trim(); }
    public String getPasswordInput() { return new String(teksPassword.getPassword()).trim(); }
    public JButton getTombolLogin() { return tombolLogin; }
    public JPasswordField getTeksPassword() { return teksPassword; }
    
    public void setLabelStatus(String pesan) { labelStatus.setText(pesan); }
    public void clearForm() {
        teksUsername.setText("");
        teksPassword.setText("");
        teksUsername.requestFocus();
    }
}