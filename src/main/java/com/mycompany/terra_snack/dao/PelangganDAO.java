package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.model.Pelanggan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA PELANGGANDAO:
 * ============================================================================
 * 1. SRP: Memisahkan seluruh query SQL tabel `pelanggan` keluar dari PelangganForm
 *    sehingga UI hanya mengurus presentasi dan DAO hanya mengurus persistensi.
 * 2. DIP: Mengimplementasikan PelangganDAOInterface sebagai abstraksi.
 * 3. SIP / ISP: Kontrak dipisah menjadi PelangganReadDAO dan PelangganWriteDAO.
 * 4. LSP: Memenuhi seluruh kontrak antarmuka secara konsisten.
 * ============================================================================
 */
public class PelangganDAO implements PelangganDAOInterface {

    @Override
    public List<Pelanggan> getAllPelanggan() {
        List<Pelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan ORDER BY pelanggan_id ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pelanggan p = new Pelanggan();
                p.setPelangganId(rs.getInt("pelanggan_id"));
                p.setNama(rs.getString("nama"));
                p.setAlamat(rs.getString("alamat"));
                p.setNoHp(rs.getString("no_hp"));

                try {
                    p.setEmail(rs.getString("email"));
                } catch (SQLException e) {
                    p.setEmail("-");
                }

                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean insert(Pelanggan pelanggan) {
        String sql = "INSERT INTO pelanggan (nama, email, no_hp, alamat) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pelanggan.getNama());
            String email = pelanggan.getEmail();
            ps.setString(2, (email == null || email.isEmpty()) ? null : email);
            ps.setString(3, pelanggan.getNoHp());
            ps.setString(4, pelanggan.getAlamat());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Pelanggan pelanggan) {
        String sql = "UPDATE pelanggan SET nama = ?, email = ?, no_hp = ?, alamat = ? WHERE pelanggan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pelanggan.getNama());
            String email = pelanggan.getEmail();
            ps.setString(2, (email == null || email.isEmpty()) ? null : email);
            ps.setString(3, pelanggan.getNoHp());
            ps.setString(4, pelanggan.getAlamat());
            ps.setInt(5, pelanggan.getPelangganId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int pelangganId) {
        String sql = "DELETE FROM pelanggan WHERE pelanggan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pelangganId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
