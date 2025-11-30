/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author gabriel
 */
public class Estadia {
    private Reservacion reservacion;
    private Habitacion habitacionAsignada;
    private Fecha fechaCheckIn;
    private Fecha fechaCheckOutProgramada;
    private ArrayList<ServicioConsumido> serviciosConsumidos;
    private boolean activa;

    // Constructor
    public Estadia(Reservacion reservacion, Habitacion habitacionAsignada) {

        this.reservacion = reservacion;
        this.habitacionAsignada = habitacionAsignada;

        this.fechaCheckIn = reservacion.getFechaInicio();
        this.fechaCheckOutProgramada = reservacion.getFechaFin();

        this.serviciosConsumidos = new ArrayList<>();
        this.activa = true;
    }
    
    // Otros métodos
    // Agregar Consumo
    public void agregarConsumo(ServicioAdicional servicio, int cantidad) {
        ServicioConsumido consumo = new ServicioConsumido(servicio, cantidad);
        serviciosConsumidos.add(consumo);
    }
    
    // Getters & Setters
    public Reservacion getReservacion() {
        return reservacion;
    }

    public Habitacion getHabitacionAsignada() {
        return habitacionAsignada;
    }

    public Fecha getFechaCheckIn() {
        return fechaCheckIn;
    }

    public Fecha getFechaCheckOutProgramada() {
        return fechaCheckOutProgramada;
    }

    public ArrayList<ServicioConsumido> getServiciosConsumidos() {
        return serviciosConsumidos;
    }

    public boolean isActiva() {
        return activa;
    }

    public void finalizar() {
        activa = false;
    }
    

}
