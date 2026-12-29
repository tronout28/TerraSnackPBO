package com.mycompany.terra_snack.dao;

/**
 * DIP & SIP/ISP:
 * Abstraksi gabungan untuk akses data pembayaran (read + write).
 */
public interface PembayaranDAOInterface extends PembayaranReadDAO, PembayaranWriteDAO {
}
