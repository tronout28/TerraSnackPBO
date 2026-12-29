package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Produk;
import java.util.List;

/**
 * Interface Segregation Principle (SIP/ISP):
 * Antarmuka khusus untuk operasi pembacaan (read) data produk.
 * Klien yang hanya membutuhkan penampilan data produk tidak dipaksa bergantung
 * pada method mutasi seperti insert/update/delete.
 */
public interface ProdukReadDAO {
    List<Produk> getAllProduk();
    List<Produk> searchProduk(String keyword);
}
