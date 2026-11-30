/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.municipal;

/**
 *
 * @author ASUS
 */
public class SuministroComercial extends Suministro{
    private String ruc;
    private String razonSocial;
    private double cargoRecoleccionDesechos;

    // CONSTRUCTOR VACIO
    public SuministroComercial() {
    }
    
    // CONSTRUCTOR CON ARGUMENTOS

    public SuministroComercial(String ruc, String razonSocial, double cargoRecoleccionDesechos, String numeroMedidor, String direccion, String nombreTitular, double lecturaAnterior, double lecturaActual) {
        super(numeroMedidor, direccion, nombreTitular, lecturaAnterior, lecturaActual);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.cargoRecoleccionDesechos = cargoRecoleccionDesechos;
    }
    
    
    // GETTERS AND SETTERS

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public double getCargoRecoleccionDesechos() {
        return cargoRecoleccionDesechos;
    }

    public void setCargoRecoleccionDesechos(double cargoRecoleccionDesechos) {
        this.cargoRecoleccionDesechos = cargoRecoleccionDesechos;
    }
    
    
    
    @Override
    public double calcularValorPagar() {
        double tarifaPlanaComercial = 0.85; // Tarifa más elevada sin subsidio
        return (calcularConsumo() * tarifaPlanaComercial) + cargoRecoleccionDesechos;
    }

    @Override
    public String generarDocumentoCobro() {
        return super.generarDocumentoCobro() + "\n"
             + "RUC: " + ruc + " | Razón Social: " + razonSocial;
    }
    
}
