package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.DetailPesanan;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi manipulasi (write) data detail pesanan.
 */
public interface DetailPesananWriteDAO {
    boolean insert(DetailPesanan dp);
    boolean update(DetailPesanan dp);
    boolean delete(int detailId);
}
