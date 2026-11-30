/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.temu;

/**
 *
 * @author ASUS
 */
public class Comprador extends UsuarioTemu {
    private String direccionEntrega;
    private boolean cuponDescuentoActivo;
    private double saldoMonedero;

    public Comprador() {
    }

    public Comprador(String direccionEntrega, boolean cuponDescuentoActivo, double saldoMonedero) {
        this.direccionEntrega = direccionEntrega;
        this.cuponDescuentoActivo = cuponDescuentoActivo;
        this.saldoMonedero = saldoMonedero;
    }

    public Comprador(int idUsuario, String nombreCompleto, String correoElectronico, String telefono, String pais, String direccionEntrega, boolean cuponDescuentoActivo, double saldoMonedero) {
        super(idUsuario, nombreCompleto, correoElectronico, telefono, pais);
        this.direccionEntrega = direccionEntrega;
        this.cuponDescuentoActivo = cuponDescuentoActivo;
        this.saldoMonedero = saldoMonedero;
    }

    public String getDireccionEntrega() { return direccionEntrega; }
    public void setDireccionEntrega(String direccionEntrega) { this.direccionEntrega = direccionEntrega; }

    public boolean isCuponDescuentoActivo() { return cuponDescuentoActivo; }
    public void setCuponDescuentoActivo(boolean cuponDescuentoActivo) { this.cuponDescuentoActivo = cuponDescuentoActivo; }

    public double getSaldoMonedero() { return saldoMonedero; }
    public void setSaldoMonedero(double saldoMonedero) { this.saldoMonedero = saldoMonedero; }

    // Regla de negocio: si tiene cupón activo y compra >= $20, descuenta $5
    public double aplicarDescuentoBienvenida(double montoCompra) {
        if (cuponDescuentoActivo && montoCompra >= 20.0) {
            return montoCompra - 5.0;
        }
        return montoCompra;
    }

    @Override
    public String toString() {
        return "Comprador{" + "nombre=" + getNombreCompleto() + ", direccion=" + direccionEntrega + ", saldo=$" + saldoMonedero + '}';
    }
}