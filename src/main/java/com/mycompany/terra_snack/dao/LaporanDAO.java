package com.mycompany.terra_snack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mycompany.terra_snack.database.DatabaseConnection;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA LAPORANDAO:
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Kelas ini bertanggung jawab KHUSUS untuk eksekusi query pelaporan,
 *      agregasi statistik penjualan, dan pendapatan bisnis.
 *    - Tidak mencampurkan logika rendering grafik chart (tugas View / DashboardAdmin).
 * 
 * 2. DIP (Dependency Inversion Principle):
 *    - Mengimplementasikan `LaporanDAOInterface` sehingga modul tingkat tinggi
 *      bergantung pada antarmuka, bukan pada kelas konkret ini secara langsung.
 * 
 * 3. SIP / ISP (Interface Segregation Principle):
 *    - `LaporanDAOInterface` memisahkan kontrak pelaporan menjadi antarmuka-antarmuka
 *      spesifik: `PendapatanReportDAO`, `PenjualanReportDAO`, dan `StatistikReportDAO`.
 *      Klien yang hanya butuh statistik tidak dipaksa bergantung pada method keuangan.
 * 
 * 4. LSP (Liskov Substitution Principle):
 *    - Mengimplementasikan seluruh kontrak antarmuka pelaporan secara sah,
 *      sehingga dapat disubstitusikan dengan mulus di DashboardAdmin.
 * ============================================================================
 *
 * @author ftih_28
 */
public class LaporanDAO implements LaporanDAOInterface {

    private Connection conn;

    public LaporanDAO() {
        this.conn = DatabaseConnection.getConnection();
    }

    public LaporanDAO(Connection conn) {
        this.conn = conn;
    }

    private Connection getConnection() {
        try {
            if (this.conn == null || this.conn.isClosed()) {
                this.conn = DatabaseConnection.getConnection();
            }
        } catch (Exception e) {
            this.conn = DatabaseConnection.getConnection();
        }
        return this.conn;
    }

    // ========================================================================
    // SIP/ISP Bagian 1: PendapatanReportDAO (Khusus Total Pendapatan Keuangan)
    // ========================================================================

    /**
     * Menghitung total seluruh pendapatan dari tabel pesanan.
     */
    @Override
    public double getTotalPendapatan() {
        double total = 0;

        try {
            String sql = "SELECT SUM(total_harga) AS total FROM pesanan";
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            System.out.println("Error getTotalPendapatan: " + e.getMessage());
        }

        return total;
    }

    // ========================================================================
    // SIP/ISP Bagian 2: PenjualanReportDAO (Khusus Rincian Histori Penjualan)
    // ========================================================================

    /**
     * Mengambil rekap penjualan produk berdasarkan filter rentang tanggal.
     */
    @Override
    public List<Object[]> getLaporanPenjualanByTanggal(
            String mulaiTanggal,
            String sampaiTanggal) {

        List<Object[]> list = new ArrayList<>();

        try {

            String sql =
                    "SELECT p.nama_produk, " +
                    "SUM(dp.qty) AS jumlah_penjualan, " +
                    "dp.harga_satuan, " +
                    "SUM(dp.subtotal) AS total " +
                    "FROM detail_pesanan dp " +
                    "JOIN produk p ON dp.produk_id = p.produk_id " +
                    "JOIN pesanan ps ON dp.pesanan_id = ps.pesanan_id " +
                    "WHERE DATE(ps.tanggal_pesanan) BETWEEN ? AND ? " +
                    "GROUP BY p.nama_produk, dp.harga_satuan " +
                    "ORDER BY jumlah_penjualan DESC";

            PreparedStatement ps = getConnection().prepareStatement(sql);

            ps.setString(1, mulaiTanggal);
            ps.setString(2, sampaiTanggal);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Object[] row = {
                    rs.getString("nama_produk"),
                    rs.getInt("jumlah_penjualan"),
                    rs.getDouble("harga_satuan"),
                    rs.getDouble("total")
                };

                list.add(row);
            }

        } catch (Exception e) {
            System.out.println(
                    "Error laporan penjualan: "
                    + e.getMessage());
        }

        return list;
    }

    /**
     * Mengambil daftar histori penjualan per transaksi.
     */
    @Override
    public List<String> getLaporanPenjualan() {
        List<String> list = new ArrayList<>();

        try {
            String sql = "SELECT tanggal_pesanan, total_harga FROM pesanan";

            PreparedStatement ps = getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String data = rs.getTimestamp("tanggal_pesanan") +
                        " | Rp" + rs.getDouble("total_harga");

                list.add(data);
            }

        } catch (Exception e) {
            System.out.println("Error getLaporanPenjualan: " + e.getMessage());
        }

        return list;
    }

    /**
     * Mengelompokkan total pendapatan penjualan per tanggal/hari.
     */
    @Override
    public Map<String, Double> getPenjualanPerHari() {

        Map<String, Double> data = new HashMap<>();

        try {

            String sql = "SELECT DATE(tanggal_pesanan) AS tanggal, " +
                    "SUM(total_harga) AS total " +
                    "FROM pesanan " +
                    "GROUP BY DATE(tanggal_pesanan) " +
                    "ORDER BY tanggal";

            PreparedStatement ps = getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                data.put(
                        rs.getString("tanggal"),
                        rs.getDouble("total"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // ========================================================================
    // SIP/ISP Bagian 3: StatistikReportDAO (Khusus Analitik & Statistik Produk)
    // ========================================================================

    /**
     * Mengambil data pemeringkatan produk terlaris berdasarkan kuantitas terjual.
     */
    @Override
    public Map<String, Integer> getProdukTerlaris() {
        Map<String, Integer> data = new HashMap<>();

        try {
            String sql = "SELECT p.nama_produk, SUM(dp.qty) AS total " +
                    "FROM detail_pesanan dp " +
                    "JOIN produk p ON dp.produk_id = p.produk_id " +
                    "GROUP BY p.nama_produk " +
                    "ORDER BY total DESC";

            PreparedStatement ps = getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String nama = rs.getString("nama_produk");
                int total = rs.getInt("total");

                data.put(nama, total);
            }

        } catch (Exception e) {
            System.out.println("Error getProdukTerlaris: " + e.getMessage());
        }

        return data;
    }

    /**
     * Mengambil rekap jumlah pesanan berdasarkan status transaksi.
     */
    @Override
    public Map<String, Integer> getJumlahPesananPerStatus() {

        Map<String, Integer> data = new HashMap<>();

        try {

            String sql = "SELECT status_pesanan, COUNT(*) total " +
                    "FROM pesanan " +
                    "GROUP BY status_pesanan";

            PreparedStatement ps = getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                data.put(
                        rs.getString("status_pesanan"),
                        rs.getInt("total"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return data;
    }
}
