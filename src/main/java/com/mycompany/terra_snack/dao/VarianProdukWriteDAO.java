package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.VarianProduk;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi manipulasi (write) data varian produk.
 */
public interface VarianProdukWriteDAO {
    boolean insert(VarianProduk varian);
    boolean update(VarianProduk varian);
    boolean delete(int varianId);
}
