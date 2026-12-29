package com.mycompany.terra_snack.services;

import com.mycompany.terra_snack.model.Pesanan;
import java.util.List;

/**
 * DIP (Dependency Inversion Principle):
 * Abstraksi layanan pemrosesan pesanan sehingga View tidak bergantung langsung
 * pada implementasi konkret OrderService.
 */
public interface OrderServiceInterface {
    boolean buatPesanan(int pelangganId);
    List<Pesanan> getAllPesanan();
    Pesanan getPesananById(int pesananId);
    boolean verifikasiPembayaran(int pesananId);
    boolean tandaiSiap(int pesananId);
    boolean selesaikanPesanan(int pesananId);
    boolean tolakPesanan(int pesananId);
    boolean hapusPesanan(int pesananId);
}
