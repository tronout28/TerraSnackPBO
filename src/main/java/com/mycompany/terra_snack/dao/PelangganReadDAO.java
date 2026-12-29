package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Pelanggan;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data pelanggan.
 */
public interface PelangganReadDAO {
    List<Pelanggan> getAllPelanggan();
}
