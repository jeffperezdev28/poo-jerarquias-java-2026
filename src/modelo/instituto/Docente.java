/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.instituto;

/**
 *
 * @author ASUS
 */
public class Docente extends Persona {
    private int idDocente;
    private String rol; // Coordinador, Administrativo, Gestor
    private String jornada;

    public Docente() {
    }

    public Docente(int idDocente, String rol, String jornada) {
        this.idDocente = idDocente;
        this.rol = rol;
        this.jornada = jornada;
    }

    public Docente(int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, int idDocente, String rol, String jornada) {
        super(idPersona, nombres, apellidos, cedula, direccion, telefono, correoElectronico, fechaNacimiento);
        this.idDocente = idDocente;
        this.rol = rol;
        this.jornada = jornada;
    }

    public int getIdDocente() { return idDocente; }
    public void setIdDocente(int idDocente) { this.idDocente = idDocente; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getJornada() { return jornada; }
    public void setJornada(String jornada) { this.jornada = jornada; }

    public double calcularSueldo() {
        double sueldoBase = 900.0;
        if (rol != null) {
            if (rol.equalsIgnoreCase("Coordinador")) {
                sueldoBase += 350.0;
            } else if (rol.equalsIgnoreCase("Gestor")) {
                sueldoBase += 200.0;
            } else if (rol.equalsIgnoreCase("Administrativo")) {
                sueldoBase += 100.0;
            }
        }
        if ("Nocturna".equalsIgnoreCase(jornada)) {
            sueldoBase += 80.0;
        }
        return sueldoBase;
    }

    @Override
    public String toString() {
        return "Docente{" + "nombres=" + getNombres() + " " + getApellidos() + ", rol=" + rol + ", jornada=" + jornada + ", sueldo=$" + calcularSueldo() + '}';
    }
}