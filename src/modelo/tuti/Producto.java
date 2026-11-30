/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.tuti;

/**
 *
 * @author ASUS
 */
public class Producto {
    private String codigoBarras;
    private String nombreProducto;
    private double precioUnitario;
    private int stock;
    private boolean gravaIva;

    public Producto() {
    }

    public Producto(String codigoBarras, String nombreProducto, double precioUnitario, int stock, boolean gravaIva) {
        this.codigoBarras = codigoBarras;
        this.nombreProducto = nombreProducto;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
        this.gravaIva = gravaIva;
    }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public boolean isGravaIva() { return gravaIva; }
    public void setGravaIva(boolean gravaIva) { this.gravaIva = gravaIva; }

    public double calcularPrecioFinal() {
        if (gravaIva) {
            return Math.round((precioUnitario * 1.15) * 100.0) / 100.0;
        }
        return precioUnitario;
    }

    @Override
    public String toString() {
        return "Producto{" + "codigo=" + codigoBarras + ", nombre=" + nombreProducto + ", pvp=$" + calcularPrecioFinal() + ", stock=" + stock + '}';
    }
}