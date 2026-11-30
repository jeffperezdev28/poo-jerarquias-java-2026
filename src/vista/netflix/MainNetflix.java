/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.netflix;

/**
 *
 * @author ASUS
 */
import modelo.netflix.Contenido;
import modelo.netflix.Pelicula;
import modelo.netflix.Serie;

public class MainNetflix {
    public static void main(String[] args) {
        // 1. Prueba directa de subclase Pelicula
        Pelicula peli1 = new Pelicula(
            1, "Interestelar", "Ciencia Ficción", 2014, "+13", 9.2,
            169, "Christopher Nolan"
        );

        System.out.println(peli1.toString());
        System.out.println("¿Apta para todo público?: " + peli1.esAptoParaTodoPublico());
        System.out.println("--------------------------------------------------");

        // 2. Prueba con Upcasting y Downcasting en Serie
        Contenido c = new Serie(
            2, "Stranger Things", "Suspenso / Sci-Fi", 2016, "+16", 8.9,
            4, 8, 55
        );

        Serie serie1 = (Serie) c; // Downcasting
        System.out.println(serie1.toString());
    }
}