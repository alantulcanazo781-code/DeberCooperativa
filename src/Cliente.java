/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ESTEFANIA
 */
public class Cliente {
    // Atributos privados
    private String idCliente;
    private String nombre;
    private String email;

    // Constructor con todos los atributos
    public Cliente(String idCliente, String nombre, String email) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.email = email;
    }

    // Constructor vacío
    public Cliente() {
    }

    // Encapsulamiento (Getters y Setters)
    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Regla de Negocio -> Imprimir
    public void imprimirInformacion() {
        System.out.println("--- Información del Cliente ---");
        System.out.println("ID: " + idCliente);
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
        System.out.println("-------------------------------");
    }
}
