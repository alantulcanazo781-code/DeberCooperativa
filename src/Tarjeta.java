/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ESTEFANIA
 */
public class Tarjeta {
    // Atributos privados
    private String numeroTarjeta;
    private Cliente titular; // Relación con la clase Cliente
    private String tipo; // Débito o Crédito
    private double limiteCredito; // Aplica solo si es Crédito

    // Constructor con todos los atributos
    public Tarjeta(String numeroTarjeta, Cliente titular, String tipo, double limiteCredito) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
        this.tipo = tipo;
        this.limiteCredito = limiteCredito;
    }

    // Constructor vacío
    public Tarjeta() {
    }

    // Encapsulamiento (Getters y Setters)
    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String numeroTarjeta) { this.numeroTarjeta = numeroTarjeta; }

    public Cliente getTitular() { return titular; }
    public void setTitular(Cliente titular) { this.titular = titular; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getLimiteCredito() { return limiteCredito; }
    public void setLimiteCredito(double limiteCredito) { this.limiteCredito = limiteCredito; }

    // Regla de Negocio -> Imprimir
    public void imprimirInformacion() {
        System.out.println("--- Información de la Tarjeta ---");
        System.out.println("Número (últimos 4): XXXX XXXX XXXX " + numeroTarjeta.substring(numeroTarjeta.length() - 4));
        System.out.println("Titular: " + (titular != null ? titular.getNombre() : "N/A"));
        System.out.println("Tipo: " + tipo);
        if (tipo.equalsIgnoreCase("Crédito")) {
            System.out.printf("Límite: $%.2f\n", limiteCredito);
            
        }
        System.out.println("---------------------------------");
    }
}
