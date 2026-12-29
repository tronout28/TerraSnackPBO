package com.mycompany.terra_snack.dao;

import com.mycompany.terra_snack.model.EventBazar;
import java.util.List;

/**
 * SIP / ISP (Interface Segregation Principle):
 * Antarmuka khusus untuk operasi pembacaan (read) data event bazar.
 */
public interface EventBazarReadDAO {
    List<EventBazar> getAllEvent();
    EventBazar getEventById(int idEvent);
}
