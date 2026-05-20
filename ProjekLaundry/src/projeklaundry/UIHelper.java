package projeklaundry;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class UIHelper {
    public static final Color CLR_PRIMARY     = new Color(52, 143, 122);   
    public static final Color CLR_PRIMARY_DRK = new Color(34, 100, 85);    
    public static final Color CLR_PRIMARY_LT  = new Color(220, 245, 240);  
    public static final Color CLR_ACCENT      = new Color(255, 138, 80);  
    public static final Color CLR_BG          = new Color(245, 252, 250); 
    public static final Color CLR_WHITE       = Color.WHITE;
    public static final Color CLR_TEXT        = new Color(40, 60, 55);
    public static final Color CLR_MUTED       = new Color(120, 160, 150);
    public static final Color CLR_DANGER      = new Color(220, 80, 60);

  
    // Font
    
    public static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_LABEL  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_INPUT  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BTN    = new Font("Segoe UI", Font.BOLD, 13);

    // Membuat tombol modern
  
    public static JButton buatTombol(String teks) {
        return buatTombol(teks, CLR_PRIMARY, CLR_WHITE);
    }

    public static JButton buatTombolAksen(String teks) {
        return buatTombol(teks, CLR_ACCENT, CLR_WHITE);
    }

    public static JButton buatTombolNetral(String teks) {
        return buatTombol(teks, new Color(230, 230, 230), CLR_TEXT);
    }

    private static JButton buatTombol(String teks, Color bg, Color fg) {
        JButton btn = new JButton(teks) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? bg.darker() :
                            getModel().isRollover() ? bg.brighter() : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BTN);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(110, 36));
        return btn;
    }

    // Field teks modern

    public static JTextField buatTextField() {
        JTextField tf = new JTextField();
        styleTextField(tf);
        return tf;
    }

    public static JPasswordField buatPasswordField() {
        JPasswordField pf = new JPasswordField();
        styleTextField(pf);
        return pf;
    }

    private static void styleTextField(JTextField tf) {
        tf.setFont(FONT_INPUT);
        tf.setBackground(CLR_WHITE);
        tf.setForeground(CLR_TEXT);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 215, 205), 1, true),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        tf.setPreferredSize(new Dimension(230, 34));
    }

    public static JLabel buatLabel(String teks) {
        JLabel lbl = new JLabel(teks);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(CLR_TEXT);
        return lbl;
    }

    public static JLabel buatLabelHeader(String teks) {
        JLabel lbl = new JLabel(teks);
        lbl.setFont(FONT_HEADER);
        lbl.setForeground(CLR_PRIMARY_DRK);
        return lbl;
    }

    public static JPanel buatPanelCard() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CLR_WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(new Color(200, 230, 220));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        return panel;
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_LABEL);
        table.setRowHeight(28);
        table.setSelectionBackground(CLR_PRIMARY_LT);
        table.setSelectionForeground(CLR_TEXT);
        table.setGridColor(new Color(210, 235, 228));
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));

        // Header
        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_HEADER);
        header.setBackground(CLR_PRIMARY);
        header.setForeground(CLR_WHITE);
        header.setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) {
                    setBackground(row % 2 == 0 ? CLR_WHITE : new Color(237, 248, 244));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });
    }
}
