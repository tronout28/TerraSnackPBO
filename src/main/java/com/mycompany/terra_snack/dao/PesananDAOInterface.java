package com.mycompany.terra_snack.dao;

/**
 * Abstraksi utama untuk akses data pesanan yang menggabungkan pembacaan dan penulisan.
 * Menerapkan DIP (Dependency Inversion Principle) dan SIP/ISP (Interface Segregation Principle).
 */
public interface PesananDAOInterface extends PesananReadDAO, PesananWriteDAO {
}
