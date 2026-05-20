package projeklaundry;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import projeklaundry.controller.ControllerLogin;
import projeklaundry.model.Model;
import projeklaundry.view.Viewdepan;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            Model model = new Model();
            Viewdepan vd = new Viewdepan();
            new ControllerLogin(model, vd);
            
            vd.setVisible(true);
        });
    }
}