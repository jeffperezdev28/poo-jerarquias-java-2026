/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.tuti;

/**
 *
 * @author ASUS
 */
public class PersonaTuti {
    private int idPersona;
    private String nombres;
    private String apellidos;
    private String cedulaRuc;
    private String telefono;
    private String direccion;

    public PersonaTuti() {
    }

    public PersonaTuti(int idPersona, String nombres, String apellidos, String cedulaRuc, String telefono, String direccion) {
        this.idPersona = idPersona;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedulaRuc = cedulaRuc;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public int getIdPersona() { return idPersona; }
    public void setIdPersona(int idPersona) { this.idPersona = idPersona; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getCedulaRuc() { return cedulaRuc; }
    public void setCedulaRuc(String cedulaRuc) { this.cedulaRuc = cedulaRuc; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    @Override
    public String toString() {
        return "PersonaTuti{" + "id=" + idPersona + ", nombres=" + nombres + " " + apellidos + ", cedulaRuc=" + cedulaRuc + '}';
    }
}