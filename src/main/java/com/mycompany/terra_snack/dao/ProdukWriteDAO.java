package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Produk;

/**
 * Interface Segregation Principle (SIP/ISP):
 * Antarmuka khusus untuk operasi manipulasi/penulisan (create, update, delete) produk.
 */
public interface ProdukWriteDAO {
    boolean insertProduk(Produk p);
    boolean updateProduk(Produk p);
    boolean deleteProduk(int produkId);
}
