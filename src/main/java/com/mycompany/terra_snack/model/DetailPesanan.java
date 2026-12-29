/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.model;

import java.math.BigDecimal;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA KELAS DETAIL PESANAN (MODEL):
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Kelas ini bertanggung jawab secara khusus memuat data rincian item pesanan
 *      (detail pesanan).
 *    - Menyediakan konstruktor yang tepat untuk setiap atribut (termasuk catatan)
 *      tanpa mencampurkan logika hitung pembayaran atau operasi database.
 * 
 * 2. OCP (Open/Closed Principle):
 *    - Terbuka untuk penambahan properti baru (melalui overload konstruktor/subclass)
 *      tanpa merusak kode pemanggil yang menggunakan konstruktor sebelumnya.
 * ============================================================================
 *
 * @author ftih_28
 */
public class DetailPesanan {

    // Atribut data item pesanan
    private int detailId;
    private int pesananId;
    private int produkId;
    private int varianId;
    private int qty;
    private BigDecimal hargaSatuan;
    private BigDecimal subtotal;
    private String catatan;

    // Konstruktor default
    public DetailPesanan() {
    }

    // Konstruktor tanpa catatan (backward compatibility)
    public DetailPesanan(int detailId, int pesananId, int produkId,
            int varianId, int qty, BigDecimal hargaSatuan,
            BigDecimal subtotal) {
        this(detailId, pesananId, produkId, varianId, qty, hargaSatuan, subtotal, null);
    }

    // Konstruktor lengkap termasuk atribut catatan
    public DetailPesanan(int detailId, int pesananId, int produkId,
            int varianId, int qty, BigDecimal hargaSatuan,
            BigDecimal subtotal, String catatan) {
        this.detailId = detailId;
        this.pesananId = pesananId;
        this.produkId = produkId;
        this.varianId = varianId;
        this.qty = qty;
        this.hargaSatuan = hargaSatuan;
        this.subtotal = subtotal;
        this.catatan = catatan;
    }

    // Getter dan Setter
    public int getDetailId() {
        return detailId;
    }

    public void setDetailId(int detailId) {
        this.detailId = detailId;
    }

    public int getPesananId() {
        return pesananId;
    }

    public void setPesananId(int pesananId) {
        this.pesananId = pesananId;
    }

    public int getProdukId() {
        return produkId;
    }

    public void setProdukId(int produkId) {
        this.produkId = produkId;
    }

    public int getVarianId() {
        return varianId;
    }

    public void setVarianId(int varianId) {
        this.varianId = varianId;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public BigDecimal getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(BigDecimal hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}
