/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package hellospringconcept;

/**
 * Ini adalah kelas "Aplikasi" utama kita.
 * Kelas ini BUTUH (dependen pada) MessageService.
 */
public class MyApp {
    
    // 1. Ini adalah DEPENDENCY (ketergantungan)
    private final MessageService service;

    // 2. Prinsip Dependency Injection (DI)
    // 'MyApp' tidak membuat 'MessageService' sendiri.
    // Ia menerimanya (disuntikkan) melalui constructor.
    public MyApp(MessageService service) {
        this.service = service;
    }
    
    // Logika bisnis aplikasi
    public void run() {
        // Menggunakan dependency yang sudah disuntikkan
        System.out.println(service.getMessage());
    }
}