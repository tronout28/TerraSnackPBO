package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.User;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi manipulasi (write) data pengguna.
 */
public interface UserWriteDAO {
    boolean insert(User user);
    boolean update(User user);
    boolean delete(int id);
}
