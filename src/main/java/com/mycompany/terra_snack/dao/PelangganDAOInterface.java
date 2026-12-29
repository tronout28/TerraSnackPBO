package com.mycompany.terra_snack.dao;

/**
 * DIP & SIP/ISP:
 * Abstraksi gabungan untuk akses data pelanggan (read + write).
 */
public interface PelangganDAOInterface extends PelangganReadDAO, PelangganWriteDAO {
}
