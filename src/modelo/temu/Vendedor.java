/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.temu;

/**
 *
 * @author ASUS
 */
public class Vendedor extends UsuarioTemu {
    private String nombreTienda;
    private String rucRegistro;
    private double calificacionEstrellas;

    public Vendedor() {
    }

    public Vendedor(String nombreTienda, String rucRegistro, double calificacionEstrellas) {
        this.nombreTienda = nombreTienda;
        this.rucRegistro = rucRegistro;
        this.calificacionEstrellas = calificacionEstrellas;
    }

    public Vendedor(int idUsuario, String nombreCompleto, String correoElectronico, String telefono, String pais, String nombreTienda, String rucRegistro, double calificacionEstrellas) {
        super(idUsuario, nombreCompleto, correoElectronico, telefono, pais);
        this.nombreTienda = nombreTienda;
        this.rucRegistro = rucRegistro;
        this.calificacionEstrellas = calificacionEstrellas;
    }

    public String getNombreTienda() { return nombreTienda; }
    public void setNombreTienda(String nombreTienda) { this.nombreTienda = nombreTienda; }

    public String getRucRegistro() { return rucRegistro; }
    public void setRucRegistro(String rucRegistro) { this.rucRegistro = rucRegistro; }

    public double getCalificacionEstrellas() { return calificacionEstrellas; }
    public void setCalificacionEstrellas(double calificacionEstrellas) { this.calificacionEstrellas = calificacionEstrellas; }

    public boolean esVendedorDestacado() {
        return calificacionEstrellas >= 4.7;
    }

    @Override
    public String toString() {
        return "Vendedor{" + "tienda=" + nombreTienda + ", calificacion=" + calificacionEstrellas + " estrellas, destacado=" + esVendedorDestacado() + '}';
    }
}