/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;

import java.sql.Connection; // Import Connection
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author HP
 */
public class crud {
    private String namaDB = "si_pttl";
    // URL diperbaiki: hanya perlu namaDB di akhir, bukan dua kali.
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    
    public crud() {
        try {
            // Memuat driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Membuat koneksi
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database " + namaDB);  
        } catch (Exception error) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + error.getMessage());
        }
    }

public void SimpanPikn(int id, String kategori, String nama, String tahun, int jumlah) {
        try {
            String sql = "INSERT INTO pikn(id_pikn, kategori_pikn, nama_pikn, tahun, jumlah) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, kategori);
            perintah.setString(3, nama);
            perintah.setString(4, tahun);
            perintah.setInt(5, jumlah);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data PIKN berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan PIKN: " + e.getMessage());
        }
    }
    public void UbahPikn(int id, String kategori, String nama, String tahun, int jumlah) {
        try {
            String sql = "UPDATE pikn SET kategori_pikn = ?, nama_pikn = ?, tahun = ?, jumlah = ? WHERE id_pikn = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, kategori);
            perintah.setString(2, nama);
            perintah.setString(3, tahun);
            perintah.setInt(4, jumlah);
            perintah.setInt(5, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data PIKN berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Ubah PIKN: " + e.getMessage());
        }
    }
    public void HapusPikn(int id) {
        try {
            String sql = "DELETE FROM pikn WHERE id_pikn = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data PIKN berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Hapus PIKN: " + e.getMessage());
        }
    }
    
    // --- Tambahkan CRUD untuk NIKN, RTP, TRIP, dan KPL dengan pola yang sama ---
    
    // --- NIKN CRUD (Nilai Ikan) ---
    public void SimpanNikn(int id, String kategori, String nama, String tahun, int jumlah) {
        try {
            String sql = "INSERT INTO nikn(id_nikn, kategori_nikn, nama_nikn, tahun, jumlah) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, kategori);
            perintah.setString(3, nama);
            perintah.setString(4, tahun);
            perintah.setInt(5, jumlah);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data NIKN berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan NIKN: " + e.getMessage());
        }
    }
     public void UbahNikn(int id, String kategori, String nama, String tahun, int jumlah) {
        try {
            String sql = "UPDATE nikn SET kategori_nikn = ?, nama_nikn = ?, tahun = ?, jumlah = ? WHERE id_nikn = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, kategori);
            perintah.setString(2, nama);
            perintah.setString(3, tahun);
            perintah.setInt(4, jumlah);
            perintah.setInt(5, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data NIKN berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Ubah NIKN: " + e.getMessage());
        }
    }
    public void HapusNikn(int id) {
        try {
            String sql = "DELETE FROM nikn WHERE id_nikn = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data NIKN berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Hapus NIKN: " + e.getMessage());
        }
    }

    // --- RTP CRUD (Rumah Tangga Perikanan) ---
     public void SimpanRtp(int id, String namaKapal, String tahun, int jumlah) {
        try {
            String sql = "INSERT INTO rtp(id_rtp, nama_kapal, tahun, jumlah) VALUES(?, ?, ?, ?)";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, namaKapal);
            perintah.setString(3, tahun);
            perintah.setInt(4, jumlah);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data RTP berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan RTP: " + e.getMessage());
        }
    }
     public void UbahRtp(int id, String namaKapal, String tahun, int jumlah) {
        try {
            String sql = "UPDATE rtp SET nama_kapal = ?, tahun = ?, jumlah = ? WHERE id_rtp = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, namaKapal);
            perintah.setString(2, tahun);
            perintah.setInt(3, jumlah);
            perintah.setInt(4, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data RTP berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Ubah RTP: " + e.getMessage());
        }
    }
    public void HapusRtp(int id) {
        try {
            String sql = "DELETE FROM rtp WHERE id_rtp = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data RTP berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Hapus RTP: " + e.getMessage());
        }
    }
    
    // --- TRIP CRUD (Trip Penangkapan Ikan) ---
    public void SimpanTrip(int id, String namaTrip, String tahun, int jumlah) {
        try {
            String sql = "INSERT INTO trip(id_trip, nama_trip, tahun, jumlah) VALUES(?, ?, ?, ?)";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, namaTrip);
            perintah.setString(3, tahun);
            perintah.setInt(4, jumlah);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data TRIP berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan TRIP: " + e.getMessage());
        }
    }
     public void UbahTrip(int id, String namaTrip, String tahun, int jumlah) {
        try {
            String sql = "UPDATE trip SET nama_trip = ?, tahun = ?, jumlah = ? WHERE id_trip = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, namaTrip);
            perintah.setString(2, tahun);
            perintah.setInt(3, jumlah);
            perintah.setInt(4, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data TRIP berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Ubah TRIP: " + e.getMessage());
        }
    }
    public void HapusTrip(int id) {
        try {
            String sql = "DELETE FROM trip WHERE id_trip = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data TRIP berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Hapus TRIP: " + e.getMessage());
        }
    }

    // --- KPL CRUD (Kapal Perikanan) ---
    public void SimpanKpl(int id, String namaKpl, String tahun, int jumlah) {
        try {
            String sql = "INSERT INTO kpl(id_kpl, nama_kpl, tahun, jumlah) VALUES(?, ?, ?, ?)";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.setString(2, namaKpl);
            perintah.setString(3, tahun);
            perintah.setInt(4, jumlah);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Kapal berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Simpan Kapal: " + e.getMessage());
        }
    }
     public void UbahKpl(int id, String namaKpl, String tahun, int jumlah) {
        try {
            String sql = "UPDATE kpl SET nama_kpl = ?, tahun = ?, jumlah = ? WHERE id_kpl = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, namaKpl);
            perintah.setString(2, tahun);
            perintah.setInt(3, jumlah);
            perintah.setInt(4, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Kapal berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Ubah Kapal: " + e.getMessage());
        }
    }
    public void HapusKpl(int id) {
        try {
            String sql = "DELETE FROM kpl WHERE id_kpl = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Kapal berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Hapus Kapal: " + e.getMessage());
        }
}
}