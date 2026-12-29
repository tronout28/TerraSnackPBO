/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.model.Pesanan;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA PESANANDAO:
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Kelas ini bertanggung jawab KHUSUS untuk operasi persistensi data transaksi
 *      pada tabel database `pesanan` (termasuk memindahkan query mentah dari
 *      PesananForm, FormUploadPembayaran, dan TrackingPesananForm).
 *    - Tidak menangani logika UI atau perhitungan pembayaran.
 * 
 * 2. DIP (Dependency Inversion Principle):
 *    - Mengimplementasikan antarmuka abstraksi sehingga modul tingkat tinggi
 *      (Dashboard, Service, Form) tidak perlu bergantung langsung pada kelas konkret ini.
 * 
 * 3. SIP / ISP (Interface Segregation Principle):
 *    - Mengimplementasikan beberapa antarmuka kecil dan spesifik:
 *      * PesananDAOInterface (PesananReadDAO + PesananWriteDAO)
 *      * PesananStatusDAO (khusus update status pesanan)
 *      * PesananTrackingDAO (khusus query & pencarian tracking pesanan)
 *      * PesananManagementDAO (khusus manajemen data lengkap di PesananForm)
 * 
 * 4. LSP (Liskov Substitution Principle):
 *    - Seluruh method mengimplementasikan kontrak interface secara konsisten
 *      tanpa melempar exception tak terduga, sehingga aman disubstitusikan.
 * ============================================================================
 *
 * @author Tannn939
 */
public class PesananDAO implements
        PesananDAOInterface,
        PesananStatusDAO,
        PesananTrackingDAO,
        PesananManagementDAO {

    /**
     * Menambahkan pesanan baru ke database (Memenuhi PesananWriteDAO).
     */
    @Override
    public boolean insert(Pesanan pesanan) {

        String sql =
                "INSERT INTO pesanan "
                + "(pelanggan_id, tanggal_pesanan, status_pesanan) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pesanan.getPelangganId());
            ps.setTimestamp(2, pesanan.getTanggalPesanan());
            ps.setString(3, pesanan.getStatusPesanan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Mengambil seluruh daftar pesanan dari database (Memenuhi PesananReadDAO).
     */
    @Override
    public List<Pesanan> getAllPesanan() {

        List<Pesanan> list = new ArrayList<>();
        String sql = "SELECT * FROM pesanan";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pesanan pesanan = new Pesanan();
                pesanan.setPesananId(rs.getInt("pesanan_id"));
                pesanan.setPelangganId(rs.getInt("pelanggan_id"));
                pesanan.setTanggalPesanan(rs.getTimestamp("tanggal_pesanan"));
                pesanan.setStatusPesanan(rs.getString("status_pesanan"));
                list.add(pesanan);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Mengambil pesanan berdasarkan ID (Memenuhi PesananReadDAO).
     */
    @Override
    public Pesanan getPesananById(int id) {

        String sql = "SELECT * FROM pesanan WHERE pesanan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pesanan pesanan = new Pesanan();
                    pesanan.setPesananId(rs.getInt("pesanan_id"));
                    pesanan.setPelangganId(rs.getInt("pelanggan_id"));
                    pesanan.setTanggalPesanan(rs.getTimestamp("tanggal_pesanan"));
                    pesanan.setStatusPesanan(rs.getString("status_pesanan"));
                    return pesanan;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Memperbarui data transaksi pesanan (Memenuhi PesananWriteDAO).
     */
    @Override
    public boolean update(Pesanan pesanan) {

        String sql =
                "UPDATE pesanan SET "
                + "pelanggan_id = ?, "
                + "tanggal_pesanan = ?, "
                + "status_pesanan = ? "
                + "WHERE pesanan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pesanan.getPelangganId());
            ps.setTimestamp(2, pesanan.getTanggalPesanan());
            ps.setString(3, pesanan.getStatusPesanan());
            ps.setInt(4, pesanan.getPesananId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Menghapus pesanan berdasarkan ID (Memenuhi PesananWriteDAO).
     */
    @Override
    public boolean delete(int id) {

        String sql = "DELETE FROM pesanan WHERE pesanan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ========================================================================
    // PesananStatusDAO (SIP/ISP: khusus pembaruan status pesanan)
    // ========================================================================

    @Override
    public boolean updateStatusByKode(String kodePesanan, String statusBaru) {
        String sql = "UPDATE pesanan SET status_pesanan = ? WHERE kode_pesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, statusBaru);
            ps.setString(2, kodePesanan);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateStatusById(int pesananId, String statusBaru) {
        String sql = "UPDATE pesanan SET status_pesanan = ? WHERE pesanan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, statusBaru);
            ps.setInt(2, pesananId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ========================================================================
    // PesananTrackingDAO (SIP/ISP: khusus tracking pesanan)
    // ========================================================================

    @Override
    public List<Object[]> getAllTrackingRows() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT ps.pesanan_id, ps.kode_pesanan, pl.nama, "
                + "ps.tanggal_pesanan, ps.total_harga, ps.status_pesanan "
                + "FROM pesanan ps "
                + "JOIN pelanggan pl ON ps.pelanggan_id = pl.pelanggan_id "
                + "ORDER BY ps.tanggal_pesanan DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("pesanan_id"),
                    rs.getString("kode_pesanan"),
                    rs.getString("nama"),
                    rs.getTimestamp("tanggal_pesanan"),
                    rs.getDouble("total_harga"),
                    rs.getString("status_pesanan")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Object[]> searchTrackingRows(String keyword) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT ps.pesanan_id, ps.kode_pesanan, pl.nama, "
                + "ps.tanggal_pesanan, ps.total_harga, ps.status_pesanan "
                + "FROM pesanan ps "
                + "JOIN pelanggan pl ON ps.pelanggan_id = pl.pelanggan_id "
                + "WHERE ps.kode_pesanan LIKE ? OR pl.nama LIKE ? "
                + "ORDER BY ps.tanggal_pesanan DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getInt("pesanan_id"),
                        rs.getString("kode_pesanan"),
                        rs.getString("nama"),
                        rs.getTimestamp("tanggal_pesanan"),
                        rs.getDouble("total_harga"),
                        rs.getString("status_pesanan")
                    });
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Map<String, Object> getDetailTrackingByKode(String kodePesanan) {
        String sql = "SELECT ps.kode_pesanan, ps.pesanan_id, "
                + "pl.nama, pl.no_hp, "
                + "ps.tanggal_pesanan, ps.metode_fulfillment, "
                + "ps.total_harga, ps.catatan, ps.status_pesanan "
                + "FROM pesanan ps "
                + "JOIN pelanggan pl ON ps.pelanggan_id = pl.pelanggan_id "
                + "WHERE ps.kode_pesanan = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodePesanan);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> detail = new HashMap<>();
                    detail.put("kode_pesanan", rs.getString("kode_pesanan"));
                    detail.put("pesanan_id", rs.getInt("pesanan_id"));
                    detail.put("nama", rs.getString("nama"));
                    detail.put("no_hp", rs.getString("no_hp"));
                    detail.put("tanggal_pesanan", rs.getTimestamp("tanggal_pesanan"));
                    detail.put("metode_fulfillment", rs.getString("metode_fulfillment"));
                    detail.put("total_harga", rs.getDouble("total_harga"));
                    detail.put("catatan", rs.getString("catatan"));
                    detail.put("status_pesanan", rs.getString("status_pesanan"));
                    return detail;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ========================================================================
    // PesananManagementDAO (SIP/ISP: khusus PesananForm)
    // ========================================================================

    @Override
    public List<Object[]> getAllPesananLengkap() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM pesanan ORDER BY pesanan_id ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("pesanan_id"),
                    rs.getString("kode_pesanan"),
                    rs.getInt("pelanggan_id"),
                    rs.getString("jenis_pesanan"),
                    rs.getTimestamp("tanggal_pesanan"),
                    rs.getString("metode_fulfillment"),
                    rs.getString("catatan"),
                    rs.getDouble("total_harga"),
                    rs.getString("status_pesanan")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean insertPesananLengkap(
            String kodePesanan,
            int pelangganId,
            String jenisPesanan,
            Timestamp tanggalPesanan,
            String metodeFulfillment,
            String catatan,
            double totalHarga,
            String statusPesanan) {

        String sql = "INSERT INTO pesanan (kode_pesanan, pelanggan_id, jenis_pesanan, tanggal_pesanan, metode_fulfillment, catatan, total_harga, status_pesanan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodePesanan);
            ps.setInt(2, pelangganId);
            ps.setString(3, jenisPesanan);
            ps.setTimestamp(4, tanggalPesanan);
            ps.setString(5, metodeFulfillment);
            ps.setString(6, catatan);
            ps.setDouble(7, totalHarga);
            ps.setString(8, statusPesanan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
