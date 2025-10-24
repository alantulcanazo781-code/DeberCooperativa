/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ESTEFANIA
 */
public class prestamo {
    // Atributos privados
    private String numeroPrestamo;
    private Cliente deudor; // Relación con la clase Cliente
    private double montoPrincipal;
    private int plazoMeses;

    // Constructor con todos los atributos
    public prestamo(String numeroPrestamo, Cliente deudor, double montoPrincipal, int plazoMeses) {
        this.numeroPrestamo = numeroPrestamo;
        this.deudor = deudor;
        this.montoPrincipal = montoPrincipal;
        this.plazoMeses = plazoMeses;
    }

    // Constructor vacío
    public prestamo() {
    }

    // Encapsulamiento (Getters y Setters)
    public String getNumeroPrestamo() { return numeroPrestamo; }
    public void setNumeroPrestamo(String numeroPrestamo) { this.numeroPrestamo = numeroPrestamo; }

    public Cliente getDeudor() { return deudor; }
    public void setDeudor(Cliente deudor) { this.deudor = deudor; }

    public double getMontoPrincipal() { return montoPrincipal; }
    public void setMontoPrincipal(double montoPrincipal) { this.montoPrincipal = montoPrincipal; }

    public int getPlazoMeses() { return plazoMeses; }
    public void setPlazoMeses(int plazoMeses) { this.plazoMeses = plazoMeses; }

    // Regla de Negocio -> Imprimir
    public void imprimirInformacion() {
        System.out.println("--- Información del Préstamo ---");
        System.out.println("Número: " + numeroPrestamo);
        System.out.println("Deudor: " + (deudor != null ? deudor.getNombre() : "N/A"));
        System.out.printf("Monto Principal: $%.2f\n", montoPrincipal);
        System.out.println("Plazo: " + plazoMeses + " meses");
        System.out.println("--------------------------------");
    }
}