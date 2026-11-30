/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.tuti;

/**
 *
 * @author ASUS
 */
public class Cliente extends PersonaTuti {
    private String correoElectronico;
    private boolean esConsumidorFinal;

    public Cliente() {
    }

    public Cliente(String correoElectronico, boolean esConsumidorFinal) {
        this.correoElectronico = correoElectronico;
        this.esConsumidorFinal = esConsumidorFinal;
    }

    public Cliente(int idPersona, String nombres, String apellidos, String cedulaRuc, String telefono, String direccion, String correoElectronico, boolean esConsumidorFinal) {
        super(idPersona, nombres, apellidos, cedulaRuc, telefono, direccion);
        this.correoElectronico = correoElectronico;
        this.esConsumidorFinal = esConsumidorFinal;
    }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    public boolean isEsConsumidorFinal() { return esConsumidorFinal; }
    public void setEsConsumidorFinal(boolean esConsumidorFinal) { this.esConsumidorFinal = esConsumidorFinal; }

    public String validarTipoFacturacion() {
        if (esConsumidorFinal || "9999999999999".equals(getCedulaRuc())) {
            return "Factura a Consumidor Final";
        }
        return "Factura con Datos (" + getNombres() + " " + getApellidos() + " - " + getCedulaRuc() + ")";
    }

    @Override
    public String toString() {
        return "Cliente{" + validarTipoFacturacion() + ", correo=" + correoElectronico + '}';
    }
}