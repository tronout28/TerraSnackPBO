package com.mycompany.terra_snack.dao;

import java.util.Map;

/**
 * Interface Segregation Principle (SIP/ISP):
 * Antarmuka spesifik untuk statistik dan analitik (produk terlaris, status pesanan).
 */
public interface StatistikReportDAO {
    Map<String, Integer> getProdukTerlaris();
    Map<String, Integer> getJumlahPesananPerStatus();
}
