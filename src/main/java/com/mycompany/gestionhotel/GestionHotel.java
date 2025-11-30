/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionhotel;
//Importar clase sistema
import GUI.Login;
import gestion.Sistema;
import modelo.Empleado;

/**
 *
 * @author gabriel
 */
public class GestionHotel {

    public static void main(String[] args) {
        Sistema sistema = new Sistema(); // Creación sistema
        Login login = new Login(sistema); // Creación login
        login.setVisible(true); // Ejecutar ventana login
        
    }
}
