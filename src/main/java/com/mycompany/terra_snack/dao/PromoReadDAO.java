package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Promo;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data promo.
 */
public interface PromoReadDAO {
    List<Promo> getAllPromo();
}
