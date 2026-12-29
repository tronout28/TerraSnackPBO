package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.model.VarianProduk;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA VARIANPRODUKDAO:
 * ============================================================================
 * 1. SRP: Hanya bertanggung jawab atas persistensi tabel `varian_produk`.
 * 2. DIP: Mengimplementasikan VarianProdukDAOInterface & mendukung injeksi Connection.
 * 3. SIP / ISP: Kontrak dipisah menjadi VarianProdukReadDAO dan VarianProdukWriteDAO.
 * 4. LSP: Memenuhi seluruh kontrak antarmuka secara konsisten dan aman disubstitusi.
 * ============================================================================
 */
public class VarianProdukDAO implements VarianProdukDAOInterface {

    private Connection conn;

    public VarianProdukDAO() {
        this.conn = DatabaseConnection.getConnection();
    }

    public VarianProdukDAO(Connection conn) {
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

    private VarianProduk mapRow(ResultSet rs) throws SQLException {
        VarianProduk varian = new VarianProduk();
        varian.setVarianId(rs.getInt("varian_id"));
        varian.setProdukId(rs.getInt("produk_id"));
        varian.setNamaVarian(rs.getString("nama_varian"));
        varian.setStokVarian(rs.getInt("stok_varian"));
        return varian;
    }

    @Override
    public List<VarianProduk> getAll() {
        List<VarianProduk> list = new ArrayList<>();
        String sql = "SELECT * FROM varian_produk";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error getAll VarianProduk: " + e.getMessage());
        }

        return list;
    }

    @Override
    public VarianProduk getById(int varianId) {
        String sql = "SELECT * FROM varian_produk WHERE varian_id = ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, varianId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getById VarianProduk: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<VarianProduk> getByProdukId(int produkId) {
        List<VarianProduk> list = new ArrayList<>();
        String sql = "SELECT * FROM varian_produk WHERE produk_id = ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, produkId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getByProdukId: " + e.getMessage());
        }

        return list;
    }

    @Override
    public boolean insert(VarianProduk varian) {
        String sql = """
                INSERT INTO varian_produk
                (produk_id, nama_varian, stok_varian)
                VALUES (?, ?, ?)
                """;

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, varian.getProdukId());
            ps.setString(2, varian.getNamaVarian());
            ps.setInt(3, varian.getStokVarian());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insert VarianProduk: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean update(VarianProduk varian) {
        String sql = """
                UPDATE varian_produk
                SET produk_id = ?,
                    nama_varian = ?,
                    stok_varian = ?
                WHERE varian_id = ?
                """;

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, varian.getProdukId());
            ps.setString(2, varian.getNamaVarian());
            ps.setInt(3, varian.getStokVarian());
            ps.setInt(4, varian.getVarianId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error update VarianProduk: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean delete(int varianId) {
        String sql = "DELETE FROM varian_produk WHERE varian_id = ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, varianId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error delete VarianProduk: " + e.getMessage());
        }

        return false;
    }
}
