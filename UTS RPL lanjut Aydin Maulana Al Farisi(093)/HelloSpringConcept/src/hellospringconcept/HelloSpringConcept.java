/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hellospringconcept;

/**
 * File 'main' ini sekarang bertindak sebagai
 * "Spring IoC Container" (versi simulasi).
 * Tugasnya adalah merakit dan menjalankan aplikasi.
 */
public class HelloSpringConcept {

    public static void main(String[] args) {
        
        // --- Ini adalah area "Inversion of Control (IoC) Container" ---
        
        // 1. Container membuat semua objek (disebut "Bean" di Spring)
        System.out.println("IOC Container: Membuat MessageService...");
        MessageService aService = new MessageService();
        
        // 2. Container "menyuntikkan" (Inject) dependency
        System.out.println("IOC Container: Membuat MyApp dan menyuntikkan MessageService...");
        MyApp application = new MyApp(aService);
        
        // --- Akhir dari area Container ---
        
        
        // 3. Container memberi tahu aplikasi untuk mulai bekerja
        System.out.println("Aplikasi: Mulai berjalan...");
        application.run();
    }
}
