/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package democrudspring;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

/**
 * File 2: REPOSITORY (Data Access Layer)
 * Mensimulasikan database. Bertanggung jawab HANYA pada manipulasi data mentah.
 * Tidak ada logika bisnis di sini.
 */
public class MahasiswaRepository {
    
    // Ini adalah simulasi "tabel database" kita
    private List<Mahasiswa> database = new ArrayList<>();

    // CREATE
    public void save(Mahasiswa m) {
        database.add(m);
        // Di Spring nyata: "INSERT INTO mahasiswa..."
    }

    // READ (All)
    public List<Mahasiswa> findAll() {
        // Mengembalikan salinan agar database aslinya aman
        return new ArrayList<>(database);
        // Di Spring nyata: "SELECT * FROM mahasiswa"
    }
    
    // READ (By ID)
    public Mahasiswa findByNim(String nim) {
        for (Mahasiswa m : database) {
            if (m.getNim().equals(nim)) {
                return m;
            }
        }
        return null; // Tidak ditemukan
    }

    // UPDATE
    public boolean update(String nim, String namaBaru) {
        Mahasiswa m = findByNim(nim);
        if (m != null) {
            m.setNama(namaBaru); // Update nama
            // Di Spring nyata: "UPDATE mahasiswa SET nama = ... WHERE nim = ..."
            return true;
        }
        return false; // Gagal update, data tidak ada
    }

    // DELETE
    public boolean deleteByNim(String nim) {
        Iterator<Mahasiswa> iterator = database.iterator();
        while (iterator.hasNext()) {
            Mahasiswa m = iterator.next();
            if (m.getNim().equals(nim)) {
                iterator.remove(); // Hapus data
                // Di Spring nyata: "DELETE FROM mahasiswa WHERE nim = ..."
                return true;
            }
        }
        return false; // Gagal hapus, data tidak ada
    }
}
