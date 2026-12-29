package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Pembayaran;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi penulisan dan verifikasi (write) data pembayaran.
 */
public interface PembayaranWriteDAO {
    void simpanPembayaran(Pembayaran p);
    void updateStatus(int pembayaranId, String statusBaru, String catatan);
}
