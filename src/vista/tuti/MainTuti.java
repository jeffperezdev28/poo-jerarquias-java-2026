/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.tuti;
import modelo.tuti.Cliente;
import modelo.tuti.Empleado;
import modelo.tuti.PersonaTuti;
import modelo.tuti.Producto;
import modelo.tuti.Proveedor;

/**
 *
 * @author ASUS
 */
public class MainTuti {
    public static void main(String[] args) {
        // 1. Instancia de Cliente y Producto
        Cliente cli1 = new Cliente(1, "Carlos", "Mendoza", "1003456789", "0991112233", "Ibarra", "cmendoza@mail.com", false);
        Producto prod1 = new Producto("786100012345", "Aceite Vegetal 1L", 2.15, 45, true);

        System.out.println(cli1.toString());
        System.out.println(prod1.toString());
        System.out.println("--------------------------------------------------");

        // 2. Upcasting y Downcasting con Empleado y Proveedor
        PersonaTuti p1 = new Empleado(2, "Andrea", "Salazar", "1009876543", "0987654321", "Atuntaqui", "CAJ-04", 2, "Vespertina");
        Empleado emp1 = (Empleado) p1;

        PersonaTuti p2 = new Proveedor(3, "Roberto", "Gómez", "1790012345001", "022456789", "Quito", "Lácteos Andinos S.A.", "Lácteos");
        Proveedor prov1 = (Proveedor) p2;

        System.out.println(emp1.toString());
        System.out.println(prov1.toString());
    }
}