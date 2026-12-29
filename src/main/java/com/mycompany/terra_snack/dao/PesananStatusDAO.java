package com.mycompany.terra_snack.dao;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka spesifik untuk memperbarui status pesanan saja.
 * Digunakan oleh FormUploadPembayaran, TrackingPesananForm, dan PesananForm
 * tanpa memaksa mereka bergantung pada operasi CRUD/tracking penuh.
 */
public interface PesananStatusDAO {
    boolean updateStatusByKode(String kodePesanan, String statusBaru);
    boolean updateStatusById(int pesananId, String statusBaru);
}
