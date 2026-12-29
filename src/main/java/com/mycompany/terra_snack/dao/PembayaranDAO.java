/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.model.Pembayaran;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA PEMBAYARANDAO:
 * ============================================================================
 * 1. SRP: Bertanggung jawab khusus atas persistensi dan query tabel `pembayaran`
 *    (memindahkan query SQL mentah dari FormUploadPembayaran ke lapisan DAO).
 * 2. DIP: Mengimplementasikan PembayaranDAOInterface sebagai abstraksi.
 * 3. SIP / ISP: Kontrak dipisah menjadi PembayaranReadDAO dan PembayaranWriteDAO.
 * 4. LSP: Memenuhi seluruh kontrak antarmuka secara konsisten.
 * ============================================================================
 *
 * @author ASUS
 */
public class PembayaranDAO implements PembayaranDAOInterface {

    // 1. Fungsi untuk menyimpan bukti pembayaran baru (PembayaranWriteDAO)
    @Override
    public void simpanPembayaran(Pembayaran p) {
        String sql = "INSERT INTO pembayaran (pesanan_id, bukti_qris, tanggal_upload, status_verifikasi) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, p.getPesananId());
            pstmt.setString(2, p.getBuktiQris());
            pstmt.setTimestamp(3, Timestamp.valueOf(p.getTanggalUpload()));
            pstmt.setString(4, p.getStatusVerifikasi());

            pstmt.executeUpdate();
            System.out.println("Data pembayaran berhasil disimpan.");
        } catch (Exception e) {
            System.out.println("Error saat menyimpan: " + e.getMessage());
        }
    }

    // 2. Fungsi untuk Admin memvalidasi (mengubah status) (PembayaranWriteDAO)
    @Override
    public void updateStatus(int pembayaranId, String statusBaru, String catatan) {
        String sql = "UPDATE pembayaran SET status_verifikasi = ?, catatan_admin = ? WHERE pembayaran_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, statusBaru);
            pstmt.setString(2, catatan);
            pstmt.setInt(3, pembayaranId);

            pstmt.executeUpdate();
            System.out.println("Status pembayaran berhasil diupdate.");
        } catch (Exception e) {
            System.out.println("Error saat update: " + e.getMessage());
        }
    }

    // 3. Mengambil daftar pembayaran menunggu verifikasi (PembayaranReadDAO)
    @Override
    public List<Object[]> getPembayaranMenunggu() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT p.pembayaran_id, ps.kode_pesanan, pl.nama, "
                + "ps.total_harga, p.status_verifikasi, p.tanggal_upload "
                + "FROM pembayaran p "
                + "JOIN pesanan ps ON p.pesanan_id = ps.pesanan_id "
                + "JOIN pelanggan pl ON ps.pelanggan_id = pl.pelanggan_id "
                + "WHERE p.status_verifikasi = 'MENUNGGU' "
                + "ORDER BY p.tanggal_upload DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("pembayaran_id"),
                    rs.getString("kode_pesanan"),
                    rs.getString("nama"),
                    "Rp " + String.format("%,d", (int) rs.getDouble("total_harga")),
                    rs.getString("status_verifikasi"),
                    rs.getTimestamp("tanggal_upload")
                });
            }
        } catch (Exception e) {
            System.out.println("Error load pembayaran: " + e.getMessage());
        }

        return list;
    }

    // 4. Mencari pembayaran menunggu berdasarkan kode pesanan / nama pelanggan (PembayaranReadDAO)
    @Override
    public List<Object[]> searchPembayaranMenunggu(String keyword) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT p.pembayaran_id, ps.kode_pesanan, pl.nama, "
                + "ps.total_harga, p.status_verifikasi, p.tanggal_upload "
                + "FROM pembayaran p "
                + "JOIN pesanan ps ON p.pesanan_id = ps.pesanan_id "
                + "JOIN pelanggan pl ON ps.pelanggan_id = pl.pelanggan_id "
                + "WHERE (ps.kode_pesanan LIKE ? OR pl.nama LIKE ?) "
                + "AND p.status_verifikasi = 'MENUNGGU' "
                + "ORDER BY p.tanggal_upload DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getInt("pembayaran_id"),
                        rs.getString("kode_pesanan"),
                        rs.getString("nama"),
                        "Rp " + String.format("%,d", (int) rs.getDouble("total_harga")),
                        rs.getString("status_verifikasi"),
                        rs.getTimestamp("tanggal_upload")
                    });
                }
            }
        } catch (Exception e) {
            System.out.println("Error mencari pembayaran: " + e.getMessage());
        }

        return list;
    }

    // 5. Mengambil nama file bukti QRIS berdasarkan ID pembayaran (PembayaranReadDAO)
    @Override
    public String getBuktiQrisById(int pembayaranId) {
        String sql = "SELECT bukti_qris FROM pembayaran WHERE pembayaran_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, pembayaranId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("bukti_qris");
                }
            }
        } catch (Exception e) {
            System.out.println("Error mengambil bukti QRIS: " + e.getMessage());
        }

        return null;
    }
}
