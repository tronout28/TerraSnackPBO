package com.mycompany.terra_snack.view;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import com.mycompany.terra_snack.services.ReportService;
import com.mycompany.terra_snack.services.ReportServiceInterface;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA LAPORANPENJUALANFORM (VIEW):
 * ============================================================================
 * 1. SRP: Hanya bertugas menampilkan teks laporan penjualan dan pendapatan.
 * 2. DIP: Bergantung pada abstraksi ReportServiceInterface (Constructor Injection),
 *    bukan kelas konkret ReportService.
 * ============================================================================
 */
public class LaporanPenjualanForm extends JFrame {

    private final JTextArea area;
    private final ReportServiceInterface service;

    public LaporanPenjualanForm() {
        this(new ReportService());
    }

    public LaporanPenjualanForm(ReportServiceInterface service) {
        this.service = service;
        setTitle("Laporan Penjualan");
        setSize(400, 400);
        setLayout(new BorderLayout());

        area = new JTextArea();

        loadData();

        add(new JScrollPane(area), BorderLayout.CENTER);
    }

    private void loadData() {
        StringBuilder sb = new StringBuilder();

        for (String data : service.getLaporanPenjualan()) {
            sb.append(data).append("\n");
        }

        sb.append("\nTotal Pendapatan: Rp")
          .append(service.getPendapatan());

        area.setText(sb.toString());
    }
}
