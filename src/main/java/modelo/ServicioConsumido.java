/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author gabriel
 */
public class ServicioConsumido {
    private ServicioAdicional servicio;
    private int cantidad;
    
    // Constructor
    public ServicioConsumido(ServicioAdicional servicio, int cantidad) {
        this.servicio = servicio;
        this.cantidad = cantidad;
    }

    // Getters & Setters
    public ServicioAdicional getServicio() {
        return servicio;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    // Otros metodos
    // Calculo Subtotal
    public double getSubtotal() {
        return servicio.getPrecio() * cantidad;
    }
}
