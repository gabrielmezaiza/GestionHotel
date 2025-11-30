/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author gabriel
 */
public class Reservacion {
    private Fecha fechaInicio;
    private Fecha fechaFin;
    private Tipo tipoHabitacion;
    private Huesped huesped;
    private Habitacion habitacion;
    
    // Constructor
    public Reservacion(Fecha fechaInicio, Fecha fechaFin, Tipo tipoHabitacion, Huesped huesped) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tipoHabitacion = tipoHabitacion;
        this.huesped = huesped;
    }
    
    // Getters & Setters
    public Fecha getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Fecha fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Fecha getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Fecha fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Tipo getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(Tipo tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        this.huesped = huesped;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }
   
}
