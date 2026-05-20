package projeklaundry.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import projeklaundry.UIHelper;

public class Viewutama extends JFrame {

    public final String[] namaKolom = {"Nama Customer", "Barang", "Berat (kg)", "Harga/kg (Rp)", "Total (Rp)"};

    // Diubah menjadi private agar tidak bisa diakses sembarangan dari luar kelas
    private JTable       tabelRiwayat;
    private JTextField   tNamaCustomer;
    private JTextField   tBarang;
    private JTextField   tBerat;
    private JTextField   tHarga;
    private JButton      tombolTambah;
    private JButton      tombolEdit;
    private JButton      tombolBayar;
    private JButton      tombolReset;
    private JButton      tombolLogout;

    public Viewutama() {
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Halaman Utama - Laundry UGM");
        setResizable(true);

        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(UIHelper.CLR_PRIMARY_DRK);
        navbar.setPreferredSize(new Dimension(0, 56));
        navbar.setBorder(new EmptyBorder(0, 20, 0, 20));

        JLabel labelNamaApp = new JLabel("LAUNDRY UGM");
        labelNamaApp.setFont(UIHelper.FONT_TITLE);
        labelNamaApp.setForeground(Color.WHITE);

        tombolLogout = UIHelper.buatTombolNetral("Logout");
        tombolLogout.setPreferredSize(new Dimension(90, 32));

        navbar.add(labelNamaApp, BorderLayout.WEST);
        navbar.add(tombolLogout, BorderLayout.EAST);

        JPanel panelForm = UIHelper.buatPanelCard();
        panelForm.setLayout(new GridBagLayout());
        panelForm.setPreferredSize(new Dimension(280, 0));
        panelForm.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 0, 4, 0);
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        JLabel lblTrx = UIHelper.buatLabelHeader("Transaksi Customer");
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 12, 0);
        panelForm.add(lblTrx, gbc);
        gbc.insets = new Insets(4, 0, 2, 0);

        tNamaCustomer = UIHelper.buatTextField();
        tBarang       = UIHelper.buatTextField();
        tBerat        = UIHelper.buatTextField();
        tHarga        = UIHelper.buatTextField();

        String[] labels = {"Nama Customer", "Barang", "Berat (kg)", "Harga / kg (Rp)"};
        JTextField[] fields = {tNamaCustomer, tBarang, tBerat, tHarga};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 2, 0);
            panelForm.add(UIHelper.buatLabel(labels[i]), gbc);
            gbc.gridy++;
            gbc.insets = new Insets(0, 0, 2, 0);
            fields[i].setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
            panelForm.add(fields[i], gbc);
        }

        gbc.gridy++;
        gbc.insets = new Insets(16, 0, 12, 0);
        JSeparator sep = new JSeparator();
        sep.setForeground(UIHelper.CLR_PRIMARY_LT);
        panelForm.add(sep, gbc);

        tombolTambah = UIHelper.buatTombol("Tambah");
        tombolEdit   = UIHelper.buatTombol("Edit");
        tombolBayar  = UIHelper.buatTombolAksen("Bayar");
        tombolReset  = UIHelper.buatTombolNetral("Reset");

        JPanel panelTombol = new JPanel(new GridLayout(2, 2, 8, 8));
        panelTombol.setOpaque(false);
        panelTombol.add(tombolTambah);
        panelTombol.add(tombolEdit);
        panelTombol.add(tombolBayar);
        panelTombol.add(tombolReset);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 0, 0);
        panelForm.add(panelTombol, gbc);

        gbc.gridy++;
        gbc.weighty = 1.0;
        panelForm.add(Box.createVerticalGlue(), gbc);
        
        JPanel panelTabel = UIHelper.buatPanelCard();
        panelTabel.setLayout(new BorderLayout(0, 12));
        panelTabel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblRiwayat = UIHelper.buatLabelHeader("Riwayat Data Laundry");
        panelTabel.add(lblRiwayat, BorderLayout.NORTH);

        tabelRiwayat = new JTable();
        UIHelper.styleTable(tabelRiwayat);
        JScrollPane scroll = new JScrollPane(tabelRiwayat);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 230, 220), 1));
        scroll.getViewport().setBackground(Color.WHITE);
        panelTabel.add(scroll, BorderLayout.CENTER);

        JPanel konten = new JPanel(new BorderLayout(16, 0));
        konten.setBackground(UIHelper.CLR_BG);
        konten.setBorder(new EmptyBorder(16, 16, 16, 16));
        konten.add(panelForm,  BorderLayout.WEST);
        konten.add(panelTabel, BorderLayout.CENTER);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UIHelper.CLR_BG);
        root.add(navbar,  BorderLayout.NORTH);
        root.add(konten,  BorderLayout.CENTER);

        setContentPane(root);
        setPreferredSize(new Dimension(900, 580));
        pack();
        setLocationRelativeTo(null);
    }

    // Getter data input teks
    public String getCust()   { return tNamaCustomer.getText().trim(); }
    public String getBarang() { return tBarang.getText().trim(); }
    public double getBerat() {
        try { return Double.parseDouble(tBerat.getText().trim()); }
        catch (NumberFormatException e) { return 0.0; }
    }
    public double getHarga() {
        try { return Double.parseDouble(tHarga.getText().trim()); }
        catch (NumberFormatException e) { return 0.0; }
    }

    // Setter data teks
    public void setCust(String v)   { tNamaCustomer.setText(v); }
    public void setBarang(String v) { tBarang.setText(v); }
    public void setBerat(String v)  { tBerat.setText(v); }
    public void setHarga(String v)  { tHarga.setText(v); }

    // GETTER KOMPONEN UI (Dibutuhkan oleh Controller)
    public JTable getTabelRiwayat() { return tabelRiwayat; }
    public JButton getTombolTambah() { return tombolTambah; }
    public JButton getTombolEdit() { return tombolEdit; }
    public JButton getTombolBayar() { return tombolBayar; }
    public JButton getTombolReset() { return tombolReset; }
    public JButton getTombolLogout() { return tombolLogout; }

    public void resetForm() {
        tNamaCustomer.setText("");
        tBarang.setText("");
        tBerat.setText("");
        tHarga.setText("");
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }
}