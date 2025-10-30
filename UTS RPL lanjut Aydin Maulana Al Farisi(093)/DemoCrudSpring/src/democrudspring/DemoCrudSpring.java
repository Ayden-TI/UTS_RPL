/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package democrudspring;

/**
 * File 5: MAIN (Spring IoC Container Simulator)
 * Tugasnya HANYA merakit semua komponen (beans) dan 
 * menjalankan aplikasi.
 */
public class DemoCrudSpring {

    public static void main(String[] args) {
        
        // --- Prinsip Inversion of Control (IoC) Dimulai ---
        // Container bertanggung jawab membuat semua objek.
        
        System.out.println("[Container] Booting...");

        // 1. Buat bean dari layer terdalam (Repository)
        System.out.println("[Container] Membuat bean MahasiswaRepository...");
        MahasiswaRepository repository = new MahasiswaRepository();

        // 2. Buat bean Service, lalu suntikkan (inject) Repository ke dalamnya.
        System.out.println("[Container] Membuat bean MahasiswaService...");
        MahasiswaService service = new MahasiswaService(repository); // DI terjadi di sini

        // 3. Buat bean Aplikasi, lalu suntikkan (inject) Service ke dalamnya.
        System.out.println("[Container] Membuat bean CrudApplication...");
        CrudApplication application = new CrudApplication(service); // DI terjadi di sini

        // --- IoC Selesai ---

        // 4. Container menjalankan aplikasi
        System.out.println("[Container] Startup complete. Menjalankan aplikasi...\n");
        application.run();
    }
}
