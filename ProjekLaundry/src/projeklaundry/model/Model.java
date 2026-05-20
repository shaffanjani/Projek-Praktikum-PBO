package projeklaundry.model;

import java.sql.*;
import javax.swing.JOptionPane;

public class Model {
    private Connection koneksi;
    private static final String URL      = "jdbc:mysql://localhost:3306/laundryugm";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public Model() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Driver MySQL modern
            koneksi = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Koneksi database berhasil.");
        } catch (Exception e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Gagal terhubung ke database!\nPastikan MySQL aktif.",
                "Koneksi Gagal", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
    }

    // --- FITUR LOGIN ---
    public boolean cekLoginAdmin(String username, String password) {
        String query = "SELECT * FROM admin WHERE username = ? AND password = ?";
        try (PreparedStatement pst = koneksi.prepareStatement(query)) {
            pst.setString(1, username);
            pst.setString(2, password);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next(); // True jika kombinasi cocok
            }
        } catch (SQLException e) {
            System.err.println("Query login error: " + e.getMessage());
            return false;
        }
    }

    // --- FITUR UTAMA LAUNDRY ---
    public String[][] getDataCustomer() {
        String query = "SELECT cust, barang, berat, harga, total FROM data";
        try (PreparedStatement ps = koneksi.prepareStatement(
                query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = ps.executeQuery()) {

            rs.last();
            int jumlah = rs.getRow();
            rs.beforeFirst();

            String[][] data = new String[jumlah][5];
            int i = 0;
            while (rs.next()) {
                data[i][0] = rs.getString("cust");
                data[i][1] = rs.getString("barang");
                data[i][2] = rs.getString("berat");
                data[i][3] = rs.getString("harga");
                data[i][4] = rs.getString("total");
                i++;
            }
            return data;
        } catch (SQLException e) {
            return new String[0][5];
        }
    }

    private boolean custExists(String cust) throws SQLException {
        String query = "SELECT COUNT(*) FROM data WHERE cust = ?";
        try (PreparedStatement ps = koneksi.prepareStatement(query)) {
            ps.setString(1, cust);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean insertData(String cust, String barang, double berat, double harga) {
        try {
            if (custExists(cust)) return false;
            double total = berat * harga;
            String query = "INSERT INTO data (cust, barang, berat, harga, total) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = koneksi.prepareStatement(query)) {
                ps.setString(1, cust);
                ps.setString(2, barang);
                ps.setDouble(3, berat);
                ps.setDouble(4, harga);
                ps.setDouble(5, total);
                ps.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean updateData(String cust, String barang, double berat, double harga) {
        try {
            if (!custExists(cust)) return false;
            double total = berat * harga;
            String query = "UPDATE data SET barang=?, berat=?, harga=?, total=? WHERE cust=?";
            try (PreparedStatement ps = koneksi.prepareStatement(query)) {
                ps.setString(1, barang);
                ps.setDouble(2, berat);
                ps.setDouble(3, harga);
                ps.setDouble(4, total);
                ps.setString(5, cust);
                ps.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            return false;
        }
    }

    public void bayarData(String cust) {
        String query = "DELETE FROM data WHERE cust = ?";
        try (PreparedStatement ps = koneksi.prepareStatement(query)) {
            ps.setString(1, cust);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Delete error: " + e.getMessage());
        }
    }
}