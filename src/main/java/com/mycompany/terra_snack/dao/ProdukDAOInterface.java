package com.mycompany.terra_snack.dao;

/**
 * Abstraksi utama untuk akses data produk.
 * Menerapkan DIP (Dependency Inversion Principle) dan SIP/ISP (Interface Segregation Principle).
 */
public interface ProdukDAOInterface extends ProdukReadDAO, ProdukWriteDAO {
}
