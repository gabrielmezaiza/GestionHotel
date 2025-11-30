/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author gabriel
 */
public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    // Constructor
    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public Fecha(Fecha f) {
        this.dia = f.dia;
        this.mes = f.mes;
        this.anio = f.anio;
    }


    // Getters & Setters
    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }

    public void setDia(int dia) { this.dia = dia; }
    public void setMes(int mes) { this.mes = mes; }
    public void setAnio(int anio) { this.anio = anio; }


    // Otros metodos
    public boolean esAntesQue(Fecha fecha2) {
        if (anio != fecha2.anio) return anio < fecha2.anio;
        if (mes != fecha2.mes) return mes < fecha2.mes;
        return dia < fecha2.dia;
    }

    public boolean esIgualA(Fecha fecha2) {
        return dia == fecha2.dia && mes == fecha2.mes && anio == fecha2.anio;
    }

    public boolean esDespuesQue(Fecha fecha2) {
        return !esAntesQue(fecha2) && !esIgualA(fecha2);
    }


    // Calculo dias entre fechas
    public int diasHasta(Fecha otra) {
    return Math.abs(aDias(otra) - aDias(this));
}

    private int aDias(Fecha f) {
        int dias = f.anio * 365;

        for (int i = 1; i < f.mes; i++) {
            dias += diasDelMes(i, f.anio);
        }

        dias += f.dia;

        if (esBisiesto(f.anio) && f.mes <= 2) {
            dias -= 1;
        }

        return dias;
    }

    private int diasDelMes(int mes, int anio) {
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return esBisiesto(anio) ? 29 : 28;
            default:
                return 30;
        }
    }

    private boolean esBisiesto(int anio) {
        return anio % 4 == 0;
    }
    
    // toString
    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
