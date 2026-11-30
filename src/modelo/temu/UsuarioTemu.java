/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.temu;

/**
 *
 * @author ASUS
 */
public class UsuarioTemu {
    private int idUsuario;
    private String nombreCompleto;
    private String correoElectronico;
    private String telefono;
    private String pais;

    public UsuarioTemu() {
    }

    public UsuarioTemu(int idUsuario, String nombreCompleto, String correoElectronico, String telefono, String pais) {
        this.idUsuario = idUsuario;
        this.nombreCompleto = nombreCompleto;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.pais = pais;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    @Override
    public String toString() {
        return "UsuarioTemu{" + "id=" + idUsuario + ", nombre=" + nombreCompleto + ", pais=" + pais + '}';
    }
}