/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hellospringconcept;

/**
 * Ini adalah "komponen" atau "service" kita.
 * Tugasnya hanya satu: menyediakan pesan.
 */
public class MessageService {
    
    public String getMessage() {
        return "Hello, World! (dari Service)";
    }
}