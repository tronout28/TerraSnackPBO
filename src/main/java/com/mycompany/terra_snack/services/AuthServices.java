/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.services;

import com.mycompany.terra_snack.dao.UserDAO;
import com.mycompany.terra_snack.dao.UserReadDAO;
import com.mycompany.terra_snack.model.User;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA AUTHSERVICES:
 * ============================================================================
 * 1. SRP: Hanya mengurus logika autentikasi (login), tidak lagi menulis SQL
 *    langsung (akses data didelegasikan ke UserDAO).
 * 2. DIP: Bergantung pada abstraksi UserReadDAO melalui Constructor Injection,
 *    bukan akses DatabaseConnection atau kelas konkret UserDAO.
 * 3. SIP / ISP: Hanya mengonsumsi UserReadDAO (tidak butuh insert/update/delete).
 * 4. LSP: Mengimplementasikan AuthServiceInterface secara konsisten.
 * ============================================================================
 *
 * @author ftih_28
 */
public class AuthServices implements AuthServiceInterface {

    private final UserReadDAO userDAO;

    public AuthServices() {
        this(new UserDAO());
    }

    public AuthServices(UserReadDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public User login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }
        return userDAO.findByUsernameAndPassword(username, password);
    }
}
