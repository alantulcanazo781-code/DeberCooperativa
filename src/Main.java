/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ESTEFANIA
 */
public class Main {
    public static void main(String[] args) {
      // 1. INSTANCIAR 3 OBJETOS DE LA CLASE CLIENTE
       

        Cliente clienteA = new Cliente("CL-100", "Carlos Ruiz", "carlos@mail.com");
        Cliente clienteB = new Cliente("CL-101", "Diana Soto", "diana@mail.com");
        
        Cliente clienteC = new Cliente(); // Usando constructor vacío
        clienteC.setIdCliente("CL-102");
        clienteC.setNombre("Ernesto Vera");
        clienteC.setEmail("ernesto@mail.com");

        // Regla de Negocio -> Imprimir
        System.out.println("--- 1. CLIENTES ---");
        clienteA.imprimirInformacion();
        clienteB.imprimirInformacion();
        clienteC.imprimirInformacion();

        // 2. INSTANCIAR 3 OBJETOS DE LA CLASE PRESTAMO

        prestamo p1 = new prestamo("P-001", clienteA, 5000.00, 18);
        
        prestamo p2 = new prestamo();
        p2.setNumeroPrestamo("P-002");
        p2.setDeudor(clienteB);
        p2.setMontoPrincipal(1500.00);
        p2.setPlazoMeses(6);

        prestamo p3 = new prestamo("P-003", clienteC, 30000.00, 36);

        // Regla de Negocio -> Imprimir
        System.out.println("\n--- 2. PRÉSTAMOS ---");
        p1.imprimirInformacion();
        p2.imprimirInformacion();
        p3.imprimirInformacion();

        // 3. INSTANCIAR 3 OBJETOS DE LA CLASE TARJETA

        Tarjeta t1 = new Tarjeta("4000123456780001", clienteA, "Débito", 0.0);
        Tarjeta t2 = new Tarjeta("4000123456780002", clienteB, "Crédito", 500.00);
        
        Tarjeta t3 = new Tarjeta(); // Usando constructor vacío
        t3.setNumeroTarjeta("4000123456780003");
        t3.setTitular(clienteC);
        t3.setTipo("Crédito");
        t3.setLimiteCredito(2500.00);

        // Regla de Negocio -> Imprimir
        System.out.println("\n--- 3. TARJETAS ---");
        t1.imprimirInformacion();
        t2.imprimirInformacion();
        t3.imprimirInformacion();
    }
}