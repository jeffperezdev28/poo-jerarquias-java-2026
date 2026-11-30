/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.tuti;

/**
 *
 * @author ASUS
 */
public class Empleado extends PersonaTuti {
    private String codigoCajero;
    private int cajaAsignada;
    private String turno;

    public Empleado() {
    }

    public Empleado(String codigoCajero, int cajaAsignada, String turno) {
        this.codigoCajero = codigoCajero;
        this.cajaAsignada = cajaAsignada;
        this.turno = turno;
    }

    public Empleado(int idPersona, String nombres, String apellidos, String cedulaRuc, String telefono, String direccion, String codigoCajero, int cajaAsignada, String turno) {
        super(idPersona, nombres, apellidos, cedulaRuc, telefono, direccion);
        this.codigoCajero = codigoCajero;
        this.cajaAsignada = cajaAsignada;
        this.turno = turno;
    }

    public String getCodigoCajero() { return codigoCajero; }
    public void setCodigoCajero(String codigoCajero) { this.codigoCajero = codigoCajero; }

    public int getCajaAsignada() { return cajaAsignada; }
    public void setCajaAsignada(int cajaAsignada) { this.cajaAsignada = cajaAsignada; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    @Override
    public String toString() {
        return "Empleado{" + "cajero=" + getNombres() + " " + getApellidos() + ", codigo=" + codigoCajero + ", caja=" + cajaAsignada + ", turno=" + turno + '}';
    }
}