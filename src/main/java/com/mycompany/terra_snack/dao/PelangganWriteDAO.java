package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Pelanggan;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi manipulasi (write) data pelanggan.
 */
public interface PelangganWriteDAO {
    boolean insert(Pelanggan pelanggan);
    boolean update(Pelanggan pelanggan);
    boolean delete(int pelangganId);
}
