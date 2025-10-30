/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package democrudspring;

import java.util.List;
import java.util.Scanner;

/**
 * File 4: APPLICATION (UI Layer)
 * Bertanggung jawab HANYA atas interaksi user (menu, input, output).
 */
public class CrudApplication {
    
    // --- Prinsip Dependency Injection (DI) ---
    // Aplikasi BUTUH Service, tapi tidak membuatnya.
    private final MahasiswaService service;

    // Dependency disuntikkan (injected) lewat constructor
    public CrudApplication(MahasiswaService service) {
        this.service = service;
    }
    // --- Akhir DI ---

    private Scanner scanner = new Scanner(System.in);

    // Metode utama untuk menjalankan aplikasi
    public void run() {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            switch (choice) {
                case 1: handleCreate(); break;
                case 2: handleRead(); break;
                case 3: handleUpdate(); break;
                case 4: handleDelete(); break;
                case 0:
                    System.out.println("Terima kasih!");
                    return;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
            System.out.println();
        }
    }

    private void showMenu() {
        System.out.println("--- Menu CRUD Mahasiswa ---");
        System.out.println("1. Tambah Data (Create)");
        System.out.println("2. Tampilkan Data (Read)");
        System.out.println("3. Ubah Data (Update)");
        System.out.println("4. Hapus Data (Delete)");
        System.out.println("0. Keluar");
        System.out.print("Pilihan Anda: ");
    }

    private void handleCreate() {
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();
        
        if (service.createMahasiswa(nim, nama)) {
            System.out.println("Data berhasil disimpan.");
        } else {
            System.out.println("Data GAGAL disimpan.");
        }
    }

    private void handleRead() {
        List<Mahasiswa> list = service.getAllMahasiswa();
        if (list.isEmpty()) {
            System.out.println("Tidak ada data.");
            return;
        }
        System.out.println("--- Daftar Mahasiswa ---");
        for (Mahasiswa m : list) {
            System.out.println("NIM: " + m.getNim() + ", Nama: " + m.getNama());
        }
    }

    private void handleUpdate() {
        System.out.print("Masukkan NIM yang akan diubah: ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama BARU: ");
        String namaBaru = scanner.nextLine();
        
        if (service.updateMahasiswa(nim, namaBaru)) {
            System.out.println("Data berhasil diubah.");
        } else {
            System.out.println("Gagal mengubah, NIM tidak ditemukan.");
        }
    }

    private void handleDelete() {
        System.out.print("Masukkan NIM yang akan dihapus: ");
        String nim = scanner.nextLine();
        
        if (service.deleteMahasiswa(nim)) {
            System.out.println("Data berhasil dihapus.");
        } else {
            System.out.println("Gagal menghapus, NIM tidak ditemukan.");
        }
    }
}