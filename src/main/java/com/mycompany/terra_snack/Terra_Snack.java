/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.terra_snack;

import com.mycompany.terra_snack.dao.LaporanDAO;
import com.mycompany.terra_snack.dao.LaporanDAOInterface;
import com.mycompany.terra_snack.dao.PesananDAO;
import com.mycompany.terra_snack.dao.PesananReadDAO;
import com.mycompany.terra_snack.dao.ProdukDAO;
import com.mycompany.terra_snack.dao.ProdukReadDAO;
import com.mycompany.terra_snack.dao.UserDAO;
import com.mycompany.terra_snack.dao.UserReadDAO;
import com.mycompany.terra_snack.database.DatabaseConnection;
import com.mycompany.terra_snack.services.AuthServiceInterface;
import com.mycompany.terra_snack.services.AuthServices;
import com.mycompany.terra_snack.view.DashboardAdmin;
import com.mycompany.terra_snack.view.DashboardStaff;
import com.mycompany.terra_snack.view.LoginForm;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA TERRA_SNACK (MAIN / COMPOSITION ROOT):
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Bertanggung jawab KHUSUS sebagai titik masuk aplikasi (entry point)
 *      dan Composition Root: memeriksa koneksi awal, merakit dependensi,
 *      lalu menjalankan UI di Event Dispatch Thread (EDT).
 * 2. DIP (Dependency Inversion Principle):
 *    - Seluruh instansiasi kelas konkret (DAO & Service) dirakit di satu tempat
 *      terluar ini, lalu disuntikkan ke View/Service melalui tipe abstraksi
 *      (interface).
 * 3. OCP (Open/Closed Principle):
 *    - Navigasi dashboard per role dikonfigurasi lewat Map<String, Supplier<JFrame>>.
 *      Menambah role baru cukup menambahkan entri baru di createRoleDashboards()
 *      tanpa mengubah kode LoginForm.
 * 4. LSP & SIP/ISP:
 *    - Setiap dashboard menerima antarmuka baca spesifik sesuai kebutuhannya
 *      (DashboardStaff: PesananReadDAO; DashboardAdmin: PesananReadDAO,
 *      ProdukReadDAO, LaporanDAOInterface).
 * ============================================================================
 *
 * @author ftih_28
 */
public class Terra_Snack {

    public static void main(String[] args) {
        setupLookAndFeel();

        boolean dbTerhubung = cekKoneksiDatabase();

        SwingUtilities.invokeLater(() -> {
            if (!dbTerhubung) {
                JOptionPane.showMessageDialog(
                        null,
                        "Database belum terhubung.\nPastikan MySQL aktif dan database 'terra_snack' tersedia.",
                        "Peringatan Koneksi",
                        JOptionPane.WARNING_MESSAGE);
            }

            LoginForm loginForm = createLoginForm();
            loginForm.setLocationRelativeTo(null);
            loginForm.setVisible(true);
        });
    }

    /**
     * Memeriksa koneksi database awal dan langsung menutup koneksi (mencegah leak).
     */
    private static boolean cekKoneksiDatabase() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Database terhubung.");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error memeriksa koneksi: " + e.getMessage());
        }
        System.out.println("Database tidak terhubung.");
        return false;
    }

    /**
     * DIP: Merakit seluruh dependensi untuk LoginForm menggunakan tipe interface.
     */
    private static LoginForm createLoginForm() {
        UserReadDAO userDAO = new UserDAO();
        AuthServiceInterface authService = new AuthServices(userDAO);
        Map<String, Supplier<JFrame>> roleDashboards = createRoleDashboards();
        return new LoginForm(authService, roleDashboards);
    }

    /**
     * OCP, LSP & ISP: Peta ekstensi dashboard berdasarkan role.
     * Setiap implementasi DAO dibuat lazy saat dashboard dibuka agar efisien.
     */
    private static Map<String, Supplier<JFrame>> createRoleDashboards() {
        Map<String, Supplier<JFrame>> dashboards = new HashMap<>();

        dashboards.put("STAFF", () -> {
            PesananReadDAO pesananDAO = new PesananDAO();
            return new DashboardStaff(pesananDAO);
        });

        dashboards.put("ADMIN", () -> {
            PesananReadDAO pesananDAO = new PesananDAO();
            ProdukReadDAO produkDAO = new ProdukDAO();
            LaporanDAOInterface laporanDAO = new LaporanDAO();
            return new DashboardAdmin(pesananDAO, produkDAO, laporanDAO);
        });

        return dashboards;
    }

    /**
     * Mengatur tampilan Nimbus agar konsisten dengan seluruh form NetBeans.
     */
    private static void setupLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            System.out.println("Gagal mengatur Nimbus Look and Feel: " + ex.getMessage());
        }
    }
}
