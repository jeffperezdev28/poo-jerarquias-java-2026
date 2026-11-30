/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.temu;

/**
 *
 * @author ASUS
 */
public class ArticuloTemu {
    private String codigoArticulo;
    private String nombre;
    private double precioOriginal;
    private double porcentajeOferta;
    private boolean envioGratis;

    public ArticuloTemu() {
    }

    public ArticuloTemu(String codigoArticulo, String nombre, double precioOriginal, double porcentajeOferta, boolean envioGratis) {
        this.codigoArticulo = codigoArticulo;
        this.nombre = nombre;
        this.precioOriginal = precioOriginal;
        this.porcentajeOferta = porcentajeOferta;
        this.envioGratis = envioGratis;
    }

    public String getCodigoArticulo() { return codigoArticulo; }
    public void setCodigoArticulo(String codigoArticulo) { this.codigoArticulo = codigoArticulo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecioOriginal() { return precioOriginal; }
    public void setPrecioOriginal(double precioOriginal) { this.precioOriginal = precioOriginal; }

    public double getPorcentajeOferta() { return porcentajeOferta; }
    public void setPorcentajeOferta(double porcentajeOferta) { this.porcentajeOferta = porcentajeOferta; }

    public boolean isEnvioGratis() { return envioGratis; }
    public void setEnvioGratis(boolean envioGratis) { this.envioGratis = envioGratis; }

    public double calcularPrecioConOferta() {
        double descuento = precioOriginal * (porcentajeOferta / 100.0);
        return Math.round((precioOriginal - descuento) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "ArticuloTemu{" + "codigo=" + codigoArticulo + ", nombre=" + nombre + ", precioFinal=$" + calcularPrecioConOferta() + ", envioGratis=" + envioGratis + '}';
    }
}