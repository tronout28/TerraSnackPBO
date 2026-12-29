package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Pesanan;

/**
 * Interface Segregation Principle (SIP/ISP):
 * Antarmuka khusus untuk operasi penulisan dan manipulasi (write/mutation) data pesanan.
 */
public interface PesananWriteDAO {
    boolean insert(Pesanan pesanan);
    boolean update(Pesanan pesanan);
    boolean delete(int id);
}
