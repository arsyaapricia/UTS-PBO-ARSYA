/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author User
 */
public class Tiket {
    private String namaFilm;
    private double waktu;
    private double harga;

    public Tiket(String namaFilm, double waktu, double harga) {
        this.namaFilm = namaFilm;
        this.waktu = waktu;
        this.harga = harga;
        
    }
    public String namaFilm() {
        return namaFilm;
    }
    public double waktu() {
        return waktu;
    }
    public double harga() {
        return harga;
    }
    public void tampilkanInfo() {
        System.out.println(namaFilm);
    }
}
