/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.temu;
import modelo.temu.ArticuloTemu;
import modelo.temu.Comprador;
import modelo.temu.UsuarioTemu;
import modelo.temu.Vendedor;
/**
 *
 * @author ASUS
 */
public class MainTemu {
    public static void main(String[] args) {
        // 1. Prueba directa de Comprador y ArticuloTemu
        Comprador comp1 = new Comprador(
            1, "Valeria Ortiz", "vortiz@mail.com", "0998877665", "Ecuador",
            "Av. Mariano Acosta, Ibarra", true, 12.50
        );
        ArticuloTemu art1 = new ArticuloTemu("TM-8841", "Audífonos Inalámbricos Pro", 30.00, 20.0, true);

        double precioConOferta = art1.calcularPrecioConOferta(); // $24.00
        double totalPagar = comp1.aplicarDescuentoBienvenida(precioConOferta); // $19.00

        System.out.println(comp1.toString());
        System.out.println(art1.toString());
        System.out.println("Total a pagar tras cupón de bienvenida: $" + totalPagar);
        System.out.println("--------------------------------------------------");

        // 2. Prueba con Upcasting y Downcasting en Vendedor
        UsuarioTemu u = new Vendedor(
            2, "Chen Wei", "chen.store@temu.com", "+8613800138000", "China",
            "TechGlobal Official", "CN-9928374", 4.9
        );

        Vendedor vend1 = (Vendedor) u; // Downcasting
        System.out.println(vend1.toString());
       
    }
}