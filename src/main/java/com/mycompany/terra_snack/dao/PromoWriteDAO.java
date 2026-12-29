package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.Promo;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi manipulasi (write) data promo.
 */
public interface PromoWriteDAO {
    boolean insertPromo(Promo pr);
    boolean updatePromo(Promo pr);
    boolean deletePromo(int promoId);
}
