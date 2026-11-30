/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.municipal;

/**
 *
 * @author ASUS
 */
public class SuministroHogar extends Suministro {
    private boolean atencionPrioritaria;
    
    // CONTRUCTOR VACIO
    
    public SuministroHogar() {
    }
    
    // CONSTRUCTOR CON ARGUMENTOS

    public SuministroHogar(boolean atencionPrioritaria, String numeroMedidor, String direccion, String nombreTitular, double lecturaAnterior, double lecturaActual) {
        super(numeroMedidor, direccion, nombreTitular, lecturaAnterior, lecturaActual);
        this.atencionPrioritaria = atencionPrioritaria;
    }

    public boolean isAtencionPrioritaria() {
        return atencionPrioritaria;
    }

    public void setAtencionPrioritaria(boolean atencionPrioritaria) {
        this.atencionPrioritaria = atencionPrioritaria;
    }

    @Override
    public double calcularValorPagar() {
        double consumo = calcularConsumo();
        double limiteBasico = 50.0;
        double subtotal;
        
        // cobro por tramos o bloques progresivos
        
        if (consumo <= limiteBasico) {
            subtotal = consumo * 0.25;
        } else {
            subtotal = (limiteBasico * 0.25) + ((consumo - limiteBasico) * 0.45);
        }
        
        // Subsidio (50% dscto) si es grupo prioritario y no supera el límite básico
        if (atencionPrioritaria && consumo <= limiteBasico) {
            subtotal = subtotal * 0.50;    
        }
        return subtotal;
        
    }
    
    
    
    
    
    
    
}
