package com.mycompany.terra_snack.services;

import java.util.List;
import java.util.Map;

import com.mycompany.terra_snack.dao.LaporanDAO;
import com.mycompany.terra_snack.dao.LaporanDAOInterface;
import com.mycompany.terra_snack.dao.PendapatanReportDAO;
import com.mycompany.terra_snack.dao.PenjualanReportDAO;
import com.mycompany.terra_snack.dao.StatistikReportDAO;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA REPORTSERVICE:
 * ============================================================================
 * 1. SRP: Menjadi penghubung khusus layanan laporan bisnis.
 * 2. DIP: Bergantung pada abstraksi antarmuka laporan (Constructor Injection),
 *    bukan instansiasi langsung kelas konkret LaporanDAO di dalam field.
 * 3. SIP / ISP: Menerima antarmuka tersegregasi (PenjualanReportDAO,
 *    PendapatanReportDAO, StatistikReportDAO).
 * 4. LSP: Mengimplementasikan ReportServiceInterface secara konsisten.
 * ============================================================================
 */
public class ReportService implements ReportServiceInterface {

    private final PenjualanReportDAO penjualanDAO;
    private final PendapatanReportDAO pendapatanDAO;
    private final StatistikReportDAO statistikDAO;

    public ReportService() {
        this(new LaporanDAO());
    }

    public ReportService(LaporanDAOInterface laporanDAO) {
        this(laporanDAO, laporanDAO, laporanDAO);
    }

    public ReportService(
            PenjualanReportDAO penjualanDAO,
            PendapatanReportDAO pendapatanDAO,
            StatistikReportDAO statistikDAO) {
        this.penjualanDAO = penjualanDAO;
        this.pendapatanDAO = pendapatanDAO;
        this.statistikDAO = statistikDAO;
    }

    @Override
    public List<String> getLaporanPenjualan() {
        return penjualanDAO.getLaporanPenjualan();
    }

    @Override
    public double getPendapatan() {
        return pendapatanDAO.getTotalPendapatan();
    }

    @Override
    public Map<String, Integer> getProdukTerlaris() {
        return statistikDAO.getProdukTerlaris();
    }
}
