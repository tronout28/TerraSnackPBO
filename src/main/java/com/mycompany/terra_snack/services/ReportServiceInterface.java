package com.mycompany.terra_snack.services;

import java.util.List;
import java.util.Map;

/**
 * DIP (Dependency Inversion Principle):
 * Abstraksi layanan pelaporan sehingga View tidak bergantung langsung
 * pada implementasi konkret ReportService.
 */
public interface ReportServiceInterface {
    List<String> getLaporanPenjualan();
    double getPendapatan();
    Map<String, Integer> getProdukTerlaris();
}
