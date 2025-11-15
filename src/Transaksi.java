package com.uts.keuangan.model;

/**
 * Class Transaksi mewakili satu entri data keuangan.
 * Menerapkan konsep OOP: Encapsulation.
 * 
 * @author Edo
 */
public class Transaksi {

    private String tanggal;    // format bebas, contoh: 2025-11-14
    private String kategori;   // contoh: Makanan, Transportasi
    private double nominal;    // angka uang
    private String catatan;    // catatan tambahan

    // Constructor lengkap
    public Transaksi(String tanggal, String kategori, double nominal, String catatan) {
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.nominal = nominal;
        this.catatan = catatan;
    }

    // ------------ Getter & Setter (ENCAPSULATION) ----------------

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        this.nominal = nominal;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    // Override toString agar JList menampilkan data dengan rapi
    @Override
    public String toString() {
        return tanggal + " | " + kategori + " | " + nominal;
    }
}
