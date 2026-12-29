/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.terra_snack.model;

import java.sql.Timestamp;

/**
 * ============================================================================
 * PENERAPAN PRINSIP SOLID PADA KELAS PESANAN (MODEL):
 * ============================================================================
 * 1. SRP (Single Responsibility Principle):
 *    - Kelas ini HANYA bertanggung jawab sebagai representasi entitas data transaksi pesanan
 *      (Domain Model / DTO).
 *    - Tidak mencampurkan logika bisnis transaksi (tugas OrderService), operasi database
 *      (tugas PesananDAO), atau komponen antarmuka grafis (tugas View).
 * 
 * 2. OCP (Open/Closed Principle) & LSP (Liskov Substitution Principle):
 *    - Struktur kelas terbuka untuk diperluas (misalnya subclass PesananPreOrder atau
 *      PesananBazar), dan setiap turunan dapat disubstitusikan secara aman tanpa
 *      merusak kontrak kelas dasar.
 * ============================================================================
 *
 * @author Tannn939
 */
public class Pesanan {

    // Atribut data pesanan (Encapsulation)
    private int       pesananId;
    private int       pelangganId;
    private Timestamp tanggalPesanan;
    private String    statusPesanan;

    // Konstruktor default
    public Pesanan() {
    }

    // Konstruktor berparameter lengkap untuk inisialisasi entitas
    public Pesanan(int pesananId, int pelangganId,
                   Timestamp tanggalPesanan, String statusPesanan) {
        this.pesananId      = pesananId;
        this.pelangganId    = pelangganId;
        this.tanggalPesanan = tanggalPesanan;
        this.statusPesanan  = statusPesanan;
    }

    // Getter dan Setter untuk mengakses dan mengubah atribut (SRP)
    public int getPesananId() {
        return pesananId;
    }

    public void setPesananId(int pesananId) {
        this.pesananId = pesananId;
    }

    public int getPelangganId() {
        return pelangganId;
    }

    public void setPelangganId(int pelangganId) {
        this.pelangganId = pelangganId;
    }

    public Timestamp getTanggalPesanan() {
        return tanggalPesanan;
    }

    public void setTanggalPesanan(Timestamp tanggalPesanan) {
        this.tanggalPesanan = tanggalPesanan;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }

    public void setStatusPesanan(String statusPesanan) {
        this.statusPesanan = statusPesanan;
    }
}
