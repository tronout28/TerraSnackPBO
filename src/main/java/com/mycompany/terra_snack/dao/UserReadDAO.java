package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.User;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data pengguna.
 * Memungkinkan AuthServices hanya bergantung pada operasi baca tanpa akses tulis.
 */
public interface UserReadDAO {
    List<User> getAllUsers();
    User getUserById(int id);
    User findByUsernameAndPassword(String username, String password);
}
