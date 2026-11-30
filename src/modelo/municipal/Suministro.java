/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.municipal;

/**
 *
 * @author ASUS
 */
public class Suministro {
    private String numeroMedidor;
    private String direccion;
    private String nombreTitular;
    private double lecturaAnterior;
    private double lecturaActual;
    
    
    // CONSTRUCTOR VACIO

    public Suministro() {
    }
        
    //CONSTRUCTOR CON ARGUMENTOS

    public Suministro(String numeroMedidor, String direccion, String nombreTitular, double lecturaAnterior, double lecturaActual) {
        this.numeroMedidor = numeroMedidor;
        this.direccion = direccion;
        this.nombreTitular = nombreTitular;
        this.lecturaAnterior = lecturaAnterior;
        this.lecturaActual = lecturaActual;
    }
    
    //GENERACION DE GETTERS Y SETTERS

    public String getNumeroMedidor() {
        return numeroMedidor;
    }

    public void setNumeroMedidor(String numeroMedidor) {
        this.numeroMedidor = numeroMedidor;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public double getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(double lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public double getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(double lecturaActual) {
        this.lecturaActual = lecturaActual;
    }
    
    
    // Métodos de lógica de negocio 
    
    public double calcularConsumo(){
        return lecturaActual - lecturaAnterior;
    }
    
    
    public double calcularValorPagar() {
        return 0.0;
    }
    
    public String generarDocumentoCobro(){
        return "=== PLANILLA DE COBRO ===\n"
             + "Medidor: " + numeroMedidor + "\n"
             + "Titular: " + nombreTitular + "\n"
             + "Dirección: " + direccion + "\n"
             + "Consumo del periodo: " + calcularConsumo() + " unidades\n"
             + "Total a pagar: $" + String.format("%.2f", calcularValorPagar());
    }
    
}
