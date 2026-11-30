/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.instituto;

import modelo.instituto.Docente;
import modelo.instituto.Estudiante;
import modelo.instituto.Persona;

/**
 *
 * @author ASUS
 */
public class MainInstituto {
    public static void main(String[] args) {
        // 1. Prueba de Estudiante con validación de cédula y matrícula
        Estudiante est1 = new Estudiante(
            1, "Juan Carlos", "Pérez", "1004768413",
            "Ibarra", "0991234567", "jperez@ist17.edu.ec", "15-05-2004",
            101, "TSDS", "2", "TSDSN241326"
        );

        System.out.println(est1.toString());
        System.out.println("¿Cédula válida?: " + est1.validarCedulaEcuatoriana());
        System.out.println("¿Matrícula válida?: " + est1.validarMatricula());
        System.out.println("--------------------------------------------------");

        // 2. Prueba de Upcasting y Downcasting con Docente
        Persona p = new Docente(
            2, "Gabriela", "Valladares", "1002937736",
            "Ibarra", "0992937736", "gvalladares@ist17.edu.ec", "15-11-1992",
            201, "Coordinador", "Nocturna"
        );

        // Downcasting para acceder a métodos propios de Docente
        Docente doc1 = (Docente) p;
        System.out.println(doc1.toString());
    }
}