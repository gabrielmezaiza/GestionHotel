/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author gabriel
 */
public class Habitacion {
    private int numero;
    private int capacidadMaxima;
    private double precioPorNoche;
    private Tipo tipo;
    private Boolean disponible;
    private Limpieza limpieza;

    // Constructor
    public Habitacion(int capacidadMaxima, double precioPorNoche, Tipo tipo) {
        this.capacidadMaxima = capacidadMaxima;
        this.precioPorNoche = precioPorNoche;
        this.tipo = tipo;

        this.disponible = true;           // Disponible al crearse
        this.limpieza = Limpieza.Limpia;  // Limpia al crearse
    }
    
    // Getters & Setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Limpieza getLimpieza() {
        return limpieza;
    }

    public void setLimpieza(Limpieza limpieza) {
        this.limpieza = limpieza;
    }
    
}
