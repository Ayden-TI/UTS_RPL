/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package democrudspring;

import java.util.List;

/**
 * File 3: SERVICE (Business Logic Layer)
 * Bertanggung jawab atas logika/aturan bisnis.
 * Ini adalah 'dependency' (ketergantungan) kita.
 */
public class MahasiswaService {
    
    // --- Prinsip Dependency Injection (DI) ---
    // Service BUTUH Repository, tapi tidak membuatnya.
    private final MahasiswaRepository repository;

    // Dependency disuntikkan (injected) lewat constructor
    public MahasiswaService(MahasiswaRepository repository) {
        this.repository = repository;
    }
    // --- Akhir DI ---

    // Logika CREATE
    public boolean createMahasiswa(String nim, String nama) {
        // Logika bisnis: Cek apakah NIM sudah ada
        if (repository.findByNim(nim) != null) {
            System.err.println("LOGIKA BISNIS: Gagal, NIM " + nim + " sudah ada.");
            return false;
        }
        // Jika lolos, teruskan ke repository
        Mahasiswa m = new Mahasiswa(nim, nama);
        repository.save(m);
        return true;
    }

    // Logika READ
    public List<Mahasiswa> getAllMahasiswa() {
        // Saat ini tidak ada logika bisnis, hanya meneruskan
        return repository.findAll();
    }

    // Logika UPDATE
    public boolean updateMahasiswa(String nim, String namaBaru) {
        // Meneruskan permintaan ke repository
        return repository.update(nim, namaBaru);
    }

    // Logika DELETE
    public boolean deleteMahasiswa(String nim) {
        // Meneruskan permintaan ke repository
        return repository.deleteByNim(nim);
    }
}
