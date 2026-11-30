/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.tuti;

/**
 *
 * @author ASUS
 */
public class Proveedor extends PersonaTuti {
    private String empresa;
    private String categoriaSuministro;

    public Proveedor() {
    }

    public Proveedor(String empresa, String categoriaSuministro) {
        this.empresa = empresa;
        this.categoriaSuministro = categoriaSuministro;
    }

    public Proveedor(int idPersona, String nombres, String apellidos, String cedulaRuc, String telefono, String direccion, String empresa, String categoriaSuministro) {
        super(idPersona, nombres, apellidos, cedulaRuc, telefono, direccion);
        this.empresa = empresa;
        this.categoriaSuministro = categoriaSuministro;
    }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getCategoriaSuministro() { return categoriaSuministro; }
    public void setCategoriaSuministro(String categoriaSuministro) { this.categoriaSuministro = categoriaSuministro; }

    @Override
    public String toString() {
        return "Proveedor{" + "contacto=" + getNombres() + ", empresa=" + empresa + ", categoria=" + categoriaSuministro + '}';
    }
}