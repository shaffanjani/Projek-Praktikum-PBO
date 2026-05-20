package projeklaundry.controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import projeklaundry.model.Model;
import projeklaundry.view.Viewdepan;
import projeklaundry.view.Viewutama;

public class ControllerLaundry {
    private final Model model;
    private final Viewutama view;

    public ControllerLaundry(Model model, Viewutama view) {
        this.model = model;
        this.view = view;

        refreshTabel();
        initListeners();
    }

    private void refreshTabel() {
        String[][] data = model.getDataCustomer();
        view.getTabelRiwayat().setModel(new DefaultTableModel(data, view.namaKolom) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        });
    }

    private String validasiInput() {
        if (view.getCust().isEmpty())   return "Nama customer tidak boleh kosong.";
        if (view.getBarang().isEmpty()) return "Nama barang tidak boleh kosong.";
        if (view.getBerat() <= 0)       return "Berat harus angka lebih dari 0.";
        if (view.getHarga() <= 0)       return "Harga harus angka lebih dari 0.";
        return null;
    }

    private void initListeners() {
        view.getTombolTambah().addActionListener(e -> {
            String err = validasiInput();
            if (err != null) { view.tampilkanPeringatan(err); return; }

            boolean sukses = model.insertData(view.getCust(), view.getBarang(), view.getBerat(), view.getHarga());
            if (sukses) {
                JOptionPane.showMessageDialog(view, "Data berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                refreshTabel();
                view.resetForm();
            } else {
                view.tampilkanPeringatan("Data customer sudah ada atau gagal disimpan!");
            }
        });

        view.getTombolEdit().addActionListener(e -> {
            String err = validasiInput();
            if (err != null) { view.tampilkanPeringatan(err); return; }

            boolean sukses = model.updateData(view.getCust(), view.getBarang(), view.getBerat(), view.getHarga());
            if (sukses) {
                JOptionPane.showMessageDialog(view, "Data berhasil diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                refreshTabel();
            } else {
                view.tampilkanPeringatan("Data customer tidak ditemukan!");
            }
        });

        view.getTombolBayar().addActionListener(e -> {
            String nama = view.getCust();
            if (nama.isEmpty()) { view.tampilkanPeringatan("Pilih data terlebih dahulu."); return; }

            int konfirmasi = JOptionPane.showConfirmDialog(view, "Konfirmasi pembayaran atas nama:\n" + nama,
                    "Konfirmasi", JOptionPane.YES_NO_OPTION);

            if (konfirmasi == JOptionPane.YES_OPTION) {
                model.bayarData(nama);
                refreshTabel();
                view.resetForm();
            }
        });

        view.getTombolReset().addActionListener(e -> view.resetForm());

        view.getTabelRiwayat().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = view.getTabelRiwayat().getSelectedRow();
                if (baris < 0) return;
                view.setCust(view.getTabelRiwayat().getValueAt(baris, 0).toString());
                view.setBarang(view.getTabelRiwayat().getValueAt(baris, 1).toString());
                view.setBerat(view.getTabelRiwayat().getValueAt(baris, 2).toString());
                view.setHarga(view.getTabelRiwayat().getValueAt(baris, 3).toString());
            }
        });

        view.getTombolLogout().addActionListener(e -> {
            int konfirmasi = JOptionPane.showConfirmDialog(view, "Yakin ingin logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                view.dispose();
                Viewdepan loginView = new Viewdepan();
                new ControllerLogin(model, loginView);
                loginView.setVisible(true);
            }
        });
    }
}