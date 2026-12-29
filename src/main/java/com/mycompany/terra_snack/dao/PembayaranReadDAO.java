package com.mycompany.terra_snack.dao;

import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data pembayaran.
 */
public interface PembayaranReadDAO {
    List<Object[]> getPembayaranMenunggu();
    List<Object[]> searchPembayaranMenunggu(String keyword);
    String getBuktiQrisById(int pembayaranId);
}
