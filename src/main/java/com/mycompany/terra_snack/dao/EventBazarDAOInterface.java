package com.mycompany.terra_snack.dao;

/**
 * DIP & SIP/ISP:
 * Abstraksi gabungan untuk akses data event bazar (read + write).
 */
public interface EventBazarDAOInterface extends EventBazarReadDAO, EventBazarWriteDAO {
}
