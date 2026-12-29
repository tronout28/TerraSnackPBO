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
import java.util.ArrayList;
import java.util.List;

import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.model.DetailPesanan;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA DETAILPESANANDAO:
 * ============================================================================
 * 1. SRP: Bertanggung jawab atas persistensi tabel `detail_pesanan` beserta
 *    penyesuaian stok varian secara transaksional (atomik dalam satu Connection).
 *    Pemetaan baris ResultSet dan penyesuaian stok dipisahkan ke helper terfokus.
 * 2. DIP: Mengimplementasikan DetailPesananDAOInterface & mendukung injeksi Connection.
 * 3. SIP / ISP: Kontrak dipisah menjadi DetailPesananReadDAO dan DetailPesananWriteDAO.
 * 4. LSP: Memenuhi seluruh kontrak antarmuka secara konsisten.
 * ============================================================================
 *
 * @author ftih_28
 */
public class DetailPesananDAO implements DetailPesananDAOInterface {

    private Connection conn;

    public DetailPesananDAO() {
        this.conn = DatabaseConnection.getConnection();
    }

    public DetailPesananDAO(Connection conn) {
        this.conn = conn;
    }

    private Connection getConnection() {
        try {
            if (this.conn == null || this.conn.isClosed()) {
                this.conn = DatabaseConnection.getConnection();
            }
        } catch (SQLException e) {
            this.conn = DatabaseConnection.getConnection();
        }
        return this.conn;
    }

    private DetailPesanan mapRow(ResultSet rs) throws SQLException {
        DetailPesanan dp = new DetailPesanan();
        dp.setDetailId(rs.getInt("detail_id"));
        dp.setPesananId(rs.getInt("pesanan_id"));
        dp.setProdukId(rs.getInt("produk_id"));
        dp.setVarianId(rs.getInt("varian_id"));
        dp.setQty(rs.getInt("qty"));
        dp.setHargaSatuan(rs.getBigDecimal("harga_satuan"));
        dp.setSubtotal(rs.getBigDecimal("subtotal"));
        return dp;
    }

    private void ubahStokVarian(Connection activeConn, int varianId, int delta) throws SQLException {
        String updateStok = "UPDATE varian_produk SET stok_varian = stok_varian + ? WHERE varian_id = ?";
        try (PreparedStatement psStok = activeConn.prepareStatement(updateStok)) {
            psStok.setInt(1, delta);
            psStok.setInt(2, varianId);
            psStok.executeUpdate();
        }
    }

    private boolean cekStokCukup(Connection activeConn, int varianId, int qtyDiminta) throws SQLException {
        String cekStok = "SELECT stok_varian FROM varian_produk WHERE varian_id = ?";
        try (PreparedStatement psCek = activeConn.prepareStatement(cekStok)) {
            psCek.setInt(1, varianId);
            try (ResultSet rs = psCek.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("stok_varian") >= qtyDiminta;
                }
            }
        }
        return true;
    }

    @Override
    public List<DetailPesanan> getAll() {
        List<DetailPesanan> list = new ArrayList<>();
        String sql = "SELECT * FROM detail_pesanan";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error getAll DetailPesanan: " + e.getMessage());
        }

        return list;
    }

    @Override
    public List<DetailPesanan> getByPesananId(int pesananId) {
        List<DetailPesanan> list = new ArrayList<>();
        String sql = "SELECT * FROM detail_pesanan WHERE pesanan_id=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, pesananId);
            System.out.println("Cari pesanan id = " + pesananId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println("Ketemu detail id = " + rs.getInt("detail_id"));
                    list.add(mapRow(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean insert(DetailPesanan dp) {
        String sql = """
                INSERT INTO detail_pesanan
                (pesanan_id, produk_id, varian_id,
                 qty, harga_satuan, subtotal)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        Connection activeConn = getConnection();
        try {
            activeConn.setAutoCommit(false);

            if (!cekStokCukup(activeConn, dp.getVarianId(), dp.getQty())) {
                activeConn.rollback();
                System.out.println("Stok tidak cukup");
                return false;
            }

            try (PreparedStatement ps = activeConn.prepareStatement(sql)) {
                ps.setInt(1, dp.getPesananId());
                ps.setInt(2, dp.getProdukId());
                ps.setInt(3, dp.getVarianId());
                ps.setInt(4, dp.getQty());
                ps.setBigDecimal(5, dp.getHargaSatuan());
                ps.setBigDecimal(6, dp.getSubtotal());

                if (ps.executeUpdate() > 0) {
                    ubahStokVarian(activeConn, dp.getVarianId(), -dp.getQty());
                }
            }

            activeConn.commit();
            return true;
        } catch (SQLException e) {
            try {
                activeConn.rollback();
            } catch (SQLException ex) {
            }
            System.out.println("Error insert DetailPesanan : " + e.getMessage());
        } finally {
            try {
                activeConn.setAutoCommit(true);
            } catch (SQLException e) {
            }
        }

        return false;
    }

    @Override
    public boolean update(DetailPesanan dp) {
        String ambil = "SELECT qty FROM detail_pesanan WHERE detail_id=?";
        String update = """
                UPDATE detail_pesanan
                SET pesanan_id=?,
                    produk_id=?,
                    varian_id=?,
                    qty=?,
                    harga_satuan=?,
                    subtotal=?
                WHERE detail_id=?
                """;

        Connection activeConn = getConnection();
        try {
            activeConn.setAutoCommit(false);

            int qtyLama = 0;
            try (PreparedStatement ps1 = activeConn.prepareStatement(ambil)) {
                ps1.setInt(1, dp.getDetailId());
                try (ResultSet rs = ps1.executeQuery()) {
                    if (rs.next()) {
                        qtyLama = rs.getInt("qty");
                    }
                }
            }

            int selisih = dp.getQty() - qtyLama;
            if (selisih != 0) {
                ubahStokVarian(activeConn, dp.getVarianId(), -selisih);
            }

            int hasil;
            try (PreparedStatement ps3 = activeConn.prepareStatement(update)) {
                ps3.setInt(1, dp.getPesananId());
                ps3.setInt(2, dp.getProdukId());
                ps3.setInt(3, dp.getVarianId());
                ps3.setInt(4, dp.getQty());
                ps3.setBigDecimal(5, dp.getHargaSatuan());
                ps3.setBigDecimal(6, dp.getSubtotal());
                ps3.setInt(7, dp.getDetailId());
                hasil = ps3.executeUpdate();
            }

            activeConn.commit();
            return hasil > 0;
        } catch (SQLException e) {
            try {
                activeConn.rollback();
            } catch (SQLException ex) {
            }
            System.out.println(e.getMessage());
        } finally {
            try {
                activeConn.setAutoCommit(true);
            } catch (SQLException e) {
            }
        }

        return false;
    }

    @Override
    public boolean delete(int detailId) {
        String ambil = "SELECT varian_id, qty FROM detail_pesanan WHERE detail_id=?";
        String hapus = "DELETE FROM detail_pesanan WHERE detail_id=?";

        Connection activeConn = getConnection();
        try {
            activeConn.setAutoCommit(false);

            int varianId = 0;
            int qty = 0;
            try (PreparedStatement ps1 = activeConn.prepareStatement(ambil)) {
                ps1.setInt(1, detailId);
                try (ResultSet rs = ps1.executeQuery()) {
                    if (rs.next()) {
                        varianId = rs.getInt("varian_id");
                        qty = rs.getInt("qty");
                    }
                }
            }

            ubahStokVarian(activeConn, varianId, qty);

            int hasil;
            try (PreparedStatement ps3 = activeConn.prepareStatement(hapus)) {
                ps3.setInt(1, detailId);
                hasil = ps3.executeUpdate();
            }

            activeConn.commit();
            return hasil > 0;
        } catch (SQLException e) {
            try {
                activeConn.rollback();
            } catch (SQLException ex) {
            }
            System.out.println(e.getMessage());
        } finally {
            try {
                activeConn.setAutoCommit(true);
            } catch (SQLException e) {
            }
        }

        return false;
    }

    @Override
    public DetailPesanan getById(int detailId) {
        String sql = "SELECT * FROM detail_pesanan WHERE detail_id = ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, detailId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getById DetailPesanan: " + e.getMessage());
        }

        return null;
    }
}
