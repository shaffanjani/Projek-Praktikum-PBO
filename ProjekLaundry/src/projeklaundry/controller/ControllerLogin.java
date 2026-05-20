package projeklaundry.controller;

import projeklaundry.model.Model;
import projeklaundry.view.Viewdepan;
import projeklaundry.view.Viewutama;

public class ControllerLogin {
    private final Model model;
    private final Viewdepan viewLogin;

    public ControllerLogin(Model model, Viewdepan viewLogin) {
        this.model = model;
        this.viewLogin = viewLogin;

        // Pasang listener tombol login ke view, logic-nya dijalankan di sini
        this.viewLogin.getTombolLogin().addActionListener(e -> prosesLogin());
        this.viewLogin.getTeksPassword().addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String username = viewLogin.getUsernameInput();
        String password = viewLogin.getPasswordInput();

        if (username.isEmpty() || password.isEmpty()) {
            viewLogin.setLabelStatus("Username dan password tidak boleh kosong.");
            return;
        }

        // Verifikasi melalui Model
        boolean loginSukses = model.cekLoginAdmin(username, password);

        if (loginSukses) {
            viewLogin.dispose(); // Tutup form login
            
            // Buka Form Utama menggunakan ControllerLaundry
            Viewutama viewUtama = new Viewutama();
            new ControllerLaundry(model, viewUtama);
            viewUtama.setVisible(true);
        } else {
            viewLogin.setLabelStatus("Username atau password salah.");
            viewLogin.clearForm();
        }
    }
}