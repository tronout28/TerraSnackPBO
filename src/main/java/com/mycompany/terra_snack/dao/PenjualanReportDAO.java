package com.mycompany.terra_snack.dao;

import java.util.List;
import java.util.Map;

/**
 * Interface Segregation Principle (SIP/ISP):
 * Antarmuka spesifik untuk pelaporan rincian penjualan dan histori penjualan.
 */
public interface PenjualanReportDAO {
    List<Object[]> getLaporanPenjualanByTanggal(String mulaiTanggal, String sampaiTanggal);
    List<String> getLaporanPenjualan();
    Map<String, Double> getPenjualanPerHari();
}
