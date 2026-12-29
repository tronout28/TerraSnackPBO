package com.mycompany.terra_snack.services;

import com.mycompany.terra_snack.model.User;

/**
 * DIP (Dependency Inversion Principle):
 * Abstraksi layanan autentikasi sehingga LoginForm tidak bergantung langsung
 * pada implementasi konkret AuthServices.
 */
public interface AuthServiceInterface {
    User login(String username, String password);
}
