package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.VarianProduk;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data varian produk.
 */
public interface VarianProdukReadDAO {
    List<VarianProduk> getAll();
    VarianProduk getById(int varianId);
    List<VarianProduk> getByProdukId(int produkId);
}
