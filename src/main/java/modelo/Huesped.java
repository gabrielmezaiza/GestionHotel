/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author gabriel
 */
public class Huesped {
    private String dni;
    private String nombres;
    private String apellidos;
    private String datosDeContacto;
    
    // Constructor
    public Huesped(String dni, String nombres, String apellidos, String datosDeContacto) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.datosDeContacto = datosDeContacto;
    }
    
    // Getters & Setters
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDatosDeContacto() {
        return datosDeContacto;
    }

    public void setDatosDeContacto(String datosDeContacto) {
        this.datosDeContacto = datosDeContacto;
    }
    
    @Override
    public String toString() {
        return dni + " - " + nombres + " " + apellidos;
    }

}
