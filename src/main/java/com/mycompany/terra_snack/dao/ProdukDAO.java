/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.model.Produk;
import com.mycompany.terra_snack.model.VarianProduk;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA PRODUKDAO:
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Kelas ini bertanggung jawab KHUSUS untuk operasi persistensi data `Produk`.
 *    - Operasi pada tabel `varian_produk` tidak lagi ditulis ulang atau diurus di sini,
 *      melainkan didelegasikan ke `VarianProdukDAO`. Dengan demikian, ProdukDAO
 *      hanya memiliki satu alasan untuk berubah (yaitu jika skema/logika produk berubah).
 * 
 * 2. DIP (Dependency Inversion Principle):
 *    - ProdukDAO mengimplementasikan `ProdukDAOInterface` sehingga modul tingkat tinggi
 *      (seperti Dashboard) dapat bergantung pada antarmuka/abstraksi, bukan kelas ini langsung.
 *    - Menggunakan dependency injection untuk dependensi `VarianProdukDAO`.
 * 
 * 3. SIP / ISP (Interface Segregation Principle):
 *    - Mengimplementasikan `ProdukDAOInterface` yang merupakan gabungan tersegregasi dari
 *      `ProdukReadDAO` (khusus membaca) dan `ProdukWriteDAO` (khusus manipulasi data).
 * 
 * 4. LSP (Liskov Substitution Principle):
 *    - Mengimplementasikan seluruh method kontrak antarmuka ProdukDAOInterface secara sah
 *      dan konsisten, sehingga ProdukDAO dapat disubstitusikan di mana pun interface
 *      ProdukReadDAO / ProdukDAOInterface diharapkan.
 * ============================================================================
 *
 * @author YodhaAce
 */
public class ProdukDAO implements ProdukDAOInterface {

    // SRP & DIP: Delegasi tanggung jawab varian produk ke abstraksi VarianProdukDAOInterface
    private final VarianProdukDAOInterface varianDAO;

    // Konstruktor default: menginisialisasi VarianProdukDAO default
    public ProdukDAO() {
        this(new VarianProdukDAO());
    }

    // Konstruktor injection (DIP): menerima implementasi VarianProdukDAOInterface dari luar
    public ProdukDAO(VarianProdukDAOInterface varianDAO) {
        this.varianDAO = varianDAO;
    }

    // ========================================================================
    // OPERASI PERSISTENSI PRODUK (Memenuhi ProdukReadDAO & ProdukWriteDAO)
    // ========================================================================

    /**
     * Membaca semua data produk dari database (ProdukReadDAO).
     */
    @Override
    public List<Produk> getAllProduk() {
        List<Produk> list = new ArrayList<>();
        String sql = "SELECT * FROM produk";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Produk p = new Produk(
                        rs.getInt("produk_id"),
                        rs.getString("nama_produk"),
                        rs.getDouble("harga"),
                        rs.getInt("stok"),
                        rs.getInt("minimal_order"),
                        rs.getString("status_produk"),
                        rs.getString("gambar_produk")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Menambahkan produk baru ke database (ProdukWriteDAO).
     */
    @Override
    public boolean insertProduk(Produk p) {
        String sql = "INSERT INTO produk (nama_produk, harga, stok, minimal_order, status_produk, gambar_produk) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaProduk());
            ps.setDouble(2, p.getHarga());
            ps.setInt(3, p.getStok());
            ps.setInt(4, p.getMinimalOrder());
            ps.setString(5, p.getStatusProduk());
            ps.setString(6, p.getGambarProduk());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Memperbarui data produk yang ada (ProdukWriteDAO).
     */
    @Override
    public boolean updateProduk(Produk p) {
        String sql = "UPDATE produk SET nama_produk = ?, harga = ?, stok = ?, minimal_order = ?, status_produk = ?, gambar_produk = ? WHERE produk_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaProduk());
            ps.setDouble(2, p.getHarga());
            ps.setInt(3, p.getStok());
            ps.setInt(4, p.getMinimalOrder());
            ps.setString(5, p.getStatusProduk());
            ps.setString(6, p.getGambarProduk());
            ps.setInt(7, p.getProdukId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Menghapus data produk berdasarkan ID (ProdukWriteDAO).
     */
    @Override
    public boolean deleteProduk(int produkId) {
        String sql = "DELETE FROM produk WHERE produk_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, produkId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Mencari data produk berdasarkan kata kunci nama (ProdukReadDAO).
     */
    @Override
    public List<Produk> searchProduk(String keyword) {
        List<Produk> list = new ArrayList<>();
        String sql = "SELECT * FROM produk WHERE nama_produk LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Produk p = new Produk(
                            rs.getInt("produk_id"),
                            rs.getString("nama_produk"),
                            rs.getDouble("harga"),
                            rs.getInt("stok"),
                            rs.getInt("minimal_order"),
                            rs.getString("status_produk"),
                            rs.getString("gambar_produk")
                    );
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ========================================================================
    // DELEGASI OPERASI VARIAN PRODUK (Mematuhi SRP & Kompatibilitas Pemanggil)
    // ========================================================================

    /**
     * SRP: Mengambil daftar varian dengan mendelegasikan ke VarianProdukDAO.
     */
    public List<VarianProduk> getVarianByProduk(int produkId) {
        return varianDAO.getByProdukId(produkId);
    }

    /**
     * SRP: Menambahkan varian dengan mendelegasikan ke VarianProdukDAO.
     */
    public boolean insertVarian(VarianProduk v) {
        return varianDAO.insert(v);
    }

    /**
     * SRP: Memperbarui varian dengan mendelegasikan ke VarianProdukDAO.
     */
    public boolean updateVarian(VarianProduk v) {
        return varianDAO.update(v);
    }

    /**
     * SRP: Menghapus varian dengan mendelegasikan ke VarianProdukDAO.
     */
    public boolean deleteVarian(int varianId) {
        return varianDAO.delete(varianId);
    }
}
