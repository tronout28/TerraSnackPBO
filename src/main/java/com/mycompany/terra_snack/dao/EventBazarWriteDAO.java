package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.EventBazar;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi manipulasi (write) data event bazar.
 */
public interface EventBazarWriteDAO {
    boolean insert(EventBazar event);
    boolean update(EventBazar event);
    boolean delete(int idEvent);
}
