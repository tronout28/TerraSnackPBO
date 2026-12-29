package com.mycompany.terra_snack.dao;

import java.sql.Timestamp;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka spesifik untuk kebutuhan manajemen pesanan lengkap pada PesananForm.
 */
public interface PesananManagementDAO {
    List<Object[]> getAllPesananLengkap();
    boolean insertPesananLengkap(
            String kodePesanan,
            int pelangganId,
            String jenisPesanan,
            Timestamp tanggalPesanan,
            String metodeFulfillment,
            String catatan,
            double totalHarga,
            String statusPesanan);
}
