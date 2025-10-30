/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package democrudspring;

/**
 * File 1: MODEL (POJO)
 * Hanya bertugas menyimpan data.
 */
public class Mahasiswa {
    private String nim;
    private String nama;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    // Getters
    public String getNim() { return nim; }
    public String getNama() { return nama; }

    // Setters (kita hanya butuh setter nama untuk update)
    public void setNama(String nama) {
        this.nama = nama;
    }
}
