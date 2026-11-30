/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.municipal;

/**
 *
 * @author ASUS
 */
public class SuministroIndustrial extends Suministro {
    private double demandaMaximaContratada;
    private double demandaRegistrada;
    private double factorPotenciaMinimo;
    private double factorPotenciaRegistrado;
    
    // CONSTRUCTOR VACIO

    public SuministroIndustrial() {
    }
    
    // CONSTRUCTOR CON ARGUMENTOS 

    public SuministroIndustrial(double demandaMaximaContratada, double demandaRegistrada, double factorPotenciaMinimo, double factorPotenciaRegistrado, String numeroMedidor, String direccion, String nombreTitular, double lecturaAnterior, double lecturaActual) {
        super(numeroMedidor, direccion, nombreTitular, lecturaAnterior, lecturaActual);
        this.demandaMaximaContratada = demandaMaximaContratada;
        this.demandaRegistrada = demandaRegistrada;
        this.factorPotenciaMinimo = factorPotenciaMinimo;
        this.factorPotenciaRegistrado = factorPotenciaRegistrado;
    }
    
    
    
    // GETTERS AND SETTERS

    public double getDemandaMaximaContratada() {
        return demandaMaximaContratada;
    }

    public void setDemandaMaximaContratada(double demandaMaximaContratada) {
        this.demandaMaximaContratada = demandaMaximaContratada;
    }

    public double getDemandaRegistrada() {
        return demandaRegistrada;
    }

    public void setDemandaRegistrada(double demandaRegistrada) {
        this.demandaRegistrada = demandaRegistrada;
    }

    public double getFactorPotenciaMinimo() {
        return factorPotenciaMinimo;
    }

    public void setFactorPotenciaMinimo(double factorPotenciaMinimo) {
        this.factorPotenciaMinimo = factorPotenciaMinimo;
    }

    public double getFactorPotenciaRegistrado() {
        return factorPotenciaRegistrado;
    }

    public void setFactorPotenciaRegistrado(double factorPotenciaRegistrado) {
        this.factorPotenciaRegistrado = factorPotenciaRegistrado;
    }
    
    @Override
    public double calcularValorPagar() {
        double tarifaBaseIndustrial = 0.65;
        double total = calcularConsumo() * tarifaBaseIndustrial;
        double multa = 0.0;

        // Multa automática si supera demanda máxima o cae bajo la norma técnica del factor de potencia
        if (demandaRegistrada > demandaMaximaContratada || factorPotenciaRegistrado < factorPotenciaMinimo) {
            multa = 150.00;
        }
        return total + multa;
    }
    
}
