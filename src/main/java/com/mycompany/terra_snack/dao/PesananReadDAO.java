package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Pesanan;
import java.util.List;

/**
 * Interface Segregation Principle (SIP/ISP):
 * Antarmuka khusus untuk operasi pembacaan (read) data pesanan.
 * Klien yang hanya membutuhkan pembacaan (seperti Dashboard) tidak dipaksa
 * bergantung pada operasi manipulasi data (insert, update, delete).
 */
public interface PesananReadDAO {
    List<Pesanan> getAllPesanan();
    Pesanan getPesananById(int id);
}
