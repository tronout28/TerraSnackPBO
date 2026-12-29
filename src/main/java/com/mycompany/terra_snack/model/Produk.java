/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.model;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA KELAS PRODUK (MODEL):
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Kelas ini HANYA bertanggung jawab sebagai representasi entitas data produk
 *      (Domain Model / Data Transfer Object).
 *    - Kelas ini TIDAK mencampurkan urusan koneksi database/SQL (tugas DAO)
 *      maupun manipulasi tampilan GUI (tugas View).
 * 
 * 2. OCP (Open/Closed Principle) & LSP (Liskov Substitution Principle):
 *    - Bersifat "Open for Extension": Kelas ini terbuka untuk diperluas
 *      (misalnya membuat subclass ProdukDiskon atau ProdukPaket).
 *    - Mematuhi LSP: Tidak ada aturan atau batasan perilaku yang dirusak;
 *      subclass nantinya dapat menggantikan kelas induk Produk secara aman.
 * ============================================================================
 *
 * @author YodhaAce
 */
public class Produk {

    // Atribut data produk (Encapsulation)
    private int produkId;
    private String namaProduk;
    private double harga;
    private int stok;
    private int minimalOrder;
    private String statusProduk;
    private String gambarProduk;

    // Konstruktor default
    public Produk() {
    }

    // Konstruktor berparameter lengkap untuk inisialisasi data
    public Produk(int produkId, String namaProduk, double harga, int stok, int minimalOrder, String statusProduk, String gambarProduk) {
        this.produkId = produkId;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
        this.minimalOrder = minimalOrder;
        this.statusProduk = statusProduk;
        this.gambarProduk = gambarProduk;
    }

    // Getter dan Setter untuk mengakses dan mengubah atribut secara aman (SRP)
    public int getProdukId() {
        return produkId;
    }
    public void setProdukId(int produkId) {
        this.produkId = produkId;
    }
    public String getNamaProduk() {
        return namaProduk;
    }
    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }
    public double getHarga() {
        return harga;
    }
    public void setHarga(double harga) {
        this.harga = harga;
    }
    public int getStok() {
        return stok;
    }
    public void setStok(int stok) {
        this.stok = stok;
    }
    public int getMinimalOrder() {
        return minimalOrder;
    }
    public void setMinimalOrder(int minimalOrder) {
        this.minimalOrder = minimalOrder;
    }
    public String getStatusProduk() {
        return statusProduk;
    }
    public void setStatusProduk(String statusProduk) {
        this.statusProduk = statusProduk;
    }
    public String getGambarProduk() {
        return gambarProduk;
    }
    public void setGambarProduk(String gambarProduk) {
        this.gambarProduk = gambarProduk;
    }
}
