/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.municipal;

import modelo.municipal.SuministroIndustrial;

/**
 *
 * @author ASUS
 */

public class MainMunicipal {
    public static void main(String[] args) {
        SuministroIndustrial fabrica1 = new SuministroIndustrial(
            500.0,       // demandaMaximaContratada
            520.0,       // demandaRegistrada
            0.92,        // factorPotenciaMinimo
            0.88,        // factorPotenciaRegistrado
            "MED-90845", // numeroMedidor
            "Parque Industrial Norte", // direccion
            "Procesadora Andina S.A.", // nombreTitular
            12500.0,     // lecturaAnterior
            14000.0      // lecturaActual
        );


        System.out.println(fabrica1.generarDocumentoCobro());
    }
}



