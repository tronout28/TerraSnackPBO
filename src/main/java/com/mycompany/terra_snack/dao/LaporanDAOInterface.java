package com.mycompany.terra_snack.dao;

/**
 * Abstraksi utama untuk akses data pelaporan.
 * Menggabungkan antarmuka-antarmuka tersegmentasi sesuai SIP/ISP dan DIP.
 */
public interface LaporanDAOInterface extends PendapatanReportDAO, PenjualanReportDAO, StatistikReportDAO {
}
