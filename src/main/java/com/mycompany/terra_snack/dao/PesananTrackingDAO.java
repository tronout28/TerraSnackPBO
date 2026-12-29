package com.mycompany.terra_snack.dao;

import java.util.List;
import java.util.Map;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka spesifik untuk kebutuhan pembacaan dan pencarian tracking pesanan.
 */
public interface PesananTrackingDAO {
    List<Object[]> getAllTrackingRows();
    List<Object[]> searchTrackingRows(String keyword);
    Map<String, Object> getDetailTrackingByKode(String kodePesanan);
}
