package com.mycompany.terra_snack.dao;

/**
 * DIP & SIP/ISP:
 * Abstraksi gabungan untuk akses data pengguna (read + write).
 */
public interface UserDAOInterface extends UserReadDAO, UserWriteDAO {
}
