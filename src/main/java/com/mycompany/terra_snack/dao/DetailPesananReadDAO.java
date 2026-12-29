package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.DetailPesanan;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data detail pesanan.
 */
public interface DetailPesananReadDAO {
    List<DetailPesanan> getAll();
    List<DetailPesanan> getByPesananId(int pesananId);
    DetailPesanan getById(int detailId);
}
