/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package gestion;
import java.util.ArrayList;
// Importar clase Empleado
import modelo.Empleado;
// Importar enum Roles
import modelo.Roles;
// Importar clase Habitacion
import modelo.Habitacion;
// Importar enum Tipo Habitacion
import modelo.Tipo;
// Importar clase Huesped
import modelo.Huesped;
// Importar clase ServicioAdicional
import modelo.ServicioAdicional;
// Importar clase Reservacion
import modelo.Reservacion;
// Importar clase Fecha
import modelo.Fecha;
// Importar clase Estadia
import modelo.Estadia;  
// Importar enum Limpieza
import modelo.Limpieza;
// Importar clase ServicioConsumido
import modelo.ServicioConsumido;
/**
 *
 * @author gabriel
 */
public class Sistema {
    public ArrayList<Empleado> empleados;
    private ArrayList<Habitacion> habitaciones; private int contHab;
    private ArrayList<Huesped> huespedes;
    private ArrayList<ServicioAdicional> serviciosAdicionales;
    private ArrayList<Reservacion> reservaciones;
    private ArrayList<Estadia> estadias;
    private Empleado empleadoLogueado; // Empleado actual

    // Constructor
    public Sistema() {
        this.empleados = new ArrayList<Empleado>();
        this.huespedes = new ArrayList<>();
        this.habitaciones = new ArrayList<>();
        this.serviciosAdicionales = new ArrayList<>();
        this.reservaciones = new ArrayList<>();
        this.estadias = new ArrayList<>();
        crearAdministradorInicial();
    }
    
    // Crear Administrador Inicial
    public void crearAdministradorInicial(){
        Empleado defaultAdmin = new Empleado("52978727", "Andy", "Nolberto", Roles.Administrador );
        defaultAdmin.setUsuario("admin");
        defaultAdmin.setContrasena("4321");
        this.empleados.add(defaultAdmin);
        
        Huesped defaultHuesped = new Huesped("6543212", "Juan" , "Perez", "jperez@yahoo.com");
        this.huespedes.add(defaultHuesped);
        
        ServicioAdicional defaultServicio = new ServicioAdicional("Lavandería", 50);
        this.serviciosAdicionales.add(defaultServicio);
        
        Empleado defaultRecepcionista = new Empleado("63913503", "Alexander", "Saavedra", Roles.Recepcionista);
        defaultRecepcionista.setUsuario("saleks");
        defaultRecepcionista.setContrasena("andi");
        this.empleados.add(defaultRecepcionista);
        
        Habitacion defaultHabitacion = new Habitacion(1, 10, Tipo.Simple);
        this.habitaciones.add(defaultHabitacion);
    }
    
    // Getters
    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public ArrayList<Huesped> getHuespedes() {
        return huespedes;
    }

    public ArrayList<Reservacion> getReservaciones() {
        return reservaciones;
    }
    
    public Empleado getEmpleadoLogueado() {
        return empleadoLogueado;
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;    
    }

    public ArrayList<Estadia> getEstadias() {
        return estadias;
    }
    
    public ArrayList<ServicioAdicional> getServicios() {
        return serviciosAdicionales;
    }

    
    //------------------------1---------------------------//
    // R1.1 Crear Empleado
    public void crearEmpleado(String dni, String nombre, String apellidos, Roles rol) {
        Empleado nuevoEmpleado = new Empleado(dni, nombre, apellidos, rol);
        empleados.add(nuevoEmpleado);
    }
    // RN1.1
    public void crearEmpleado(Empleado nuevoEmpleado) {
        empleados.add(nuevoEmpleado);
    }
    
    // R1.2 Modificar Empleado
    // private void modificarEmpleado(Empleado empleado)
    
    // R1.3 Eliminar Empleado
    public void eliminarEmpleado(Empleado empleadoBorrar){
        for (int i = 0; i < this.empleados.size(); i++) {
            if (empleados.get(i) == empleadoBorrar){
                empleados.remove(i);
                break;
            }
        }
    }
    //------------------------2---------------------------//
    // R2.1 Registrar Habitacion
    public void registrarHabitacion(int capacidadMaxima, double precioPorNoche, Tipo tipo) {
        Habitacion nuevaHabitacion = new Habitacion(capacidadMaxima, precioPorNoche, tipo);
        habitaciones.add(nuevaHabitacion);
    }
    
    public Habitacion registrarHabitacion(Habitacion habitacion) {
        if(habitacion != null){
            habitacion.setNumero(++contHab);
            habitaciones.add(habitacion);
            return habitacion;
        }
        return null;
    }
    
    // R2.2 Modificar Habitacion
    // private void modificarHabitacion(Habitacion habitacion)
    
    // R2.3 Eliminar Habitacion
    public void eliminarHabitacion(Habitacion habitacionBorrar){
        for (int i = 0; i < this.habitaciones.size(); i++) {
            if (habitaciones.get(i) == habitacionBorrar){
                habitaciones.remove(i);
                break;
            }
        }
    }
    //------------------------3---------------------------//
    // R3.1 Registrar Huesped
    public void registrarHuesped(String dni, String nombres, String apellidos, String datosDeContacto) {
        Huesped nuevoHuesped = new Huesped(dni, nombres, apellidos, datosDeContacto);
        huespedes.add(nuevoHuesped);
    }
    public void registrarHuesped(Huesped nuevoHuesped) {
        huespedes.add(nuevoHuesped);
    }
    
    // R3.2 Modificar Huesped
    // private void modificarHuesped(Huesped huesped)
    
    // R3.3 Eliminar Huesped
    public void eliminarHuesped(Huesped huespedBorrar){
        for (int i = 0; i < this.huespedes.size(); i++) {
            if (huespedes.get(i) == huespedBorrar){
                huespedes.remove(i);
                break;
            }
        }
    }
    //------------------------4---------------------------//
    // R4.1 Registrar Servicio Adicional
    private void registrarServicioAdicional(String nombre, double precio) {
        ServicioAdicional nuevoServicioAdicional = new ServicioAdicional(nombre, precio);
        serviciosAdicionales.add(nuevoServicioAdicional);
    }
    // R4.2 Modificar Servicio Adicional
    // private void modificarServicioAdicional(ServicioAdicional servicioAdicional)
    
    // R4.3 Eliminar Servicio Adicional
    private void eliminarServicioAdicional(ServicioAdicional servicioAdicionalBorrar){
        for (int i = 0; i < this.serviciosAdicionales.size(); i++) {
            if (serviciosAdicionales.get(i) == servicioAdicionalBorrar){
                serviciosAdicionales.remove(i);
                break;
            }
        }
    }
    //------------------------5---------------------------//
    // R5.1.1 Habitacion Disponible en Rango
    private boolean habitacionDisponibleEnRango(Habitacion habitacion, Fecha inicio, Fecha fin) {
        for (Reservacion r : reservaciones) {
            if (r != null && r.getHabitacion().equals(habitacion)) {

                // Si NO son completamente separadas, se solapan
                boolean noSeSolapan
                        = fin.esAntesQue(r.getFechaInicio())
                        || inicio.esDespuesQue(r.getFechaFin());

                if (!noSeSolapan) {
                    return false; // Hay cruce de fechas → NO disponible
                }
            }
        }

        return true; // Ninguna reserva cruza → disponible
    }

    // R5.1.2 Crear reservación
    public void crearReservacion(Fecha fechaInicio, Fecha fechaFin, Tipo tipoHabitacion, Huesped huesped) {
        if (fechaFin.esAntesQue(fechaInicio)) {
            System.out.println("La fecha fin no puede ser menor que la fecha inicio.");
            return;
        }

        // Solo se crea la reservación con TIPO, no con HABITACION
        Reservacion nuevaReservacion = new Reservacion(fechaInicio, fechaFin, tipoHabitacion, huesped);

        reservaciones.add(nuevaReservacion);

        System.out.println("Reservación creada (habitación se asignará en el check-in).");
    }
    //------------------------6---------------------------//
    // R6
    // R6.1 verificar Estadia activa
    private boolean estadiaActivaEnHabitacion(Habitacion h) {
        for (Estadia e : estadias) {
            if (e.isActiva() && e.getHabitacionAsignada() == h) {
                return true;
            }
        }
        return false;
    }
    // R6.2
    public void registrarCheckIn(Reservacion reservacion) {
        Habitacion habitacionAsignada = null;

        // Buscar habitación limpia y disponible del mismo tipo
        for (Habitacion h : habitaciones) {

            boolean mismaCategoria = h.getTipo() == reservacion.getTipoHabitacion();
            boolean limpia = h.getLimpieza() == Limpieza.Limpia;
            boolean disponible = h.getDisponible() == true;
            boolean noOcupada = !estadiaActivaEnHabitacion(h);

            if (mismaCategoria && limpia && disponible && noOcupada) {
                habitacionAsignada = h;
                break;
            }
        }

        if (habitacionAsignada == null) {
            System.out.println("No hay habitaciones adecuadas para hacer check-in.");
            return;
        }

        // Asignar habitación a la reservación
        reservacion.setHabitacion(habitacionAsignada);

        // Crear estadía
        Estadia nuevaEstadia = new Estadia(reservacion, habitacionAsignada);
        estadias.add(nuevaEstadia);

        // Cambiar estado de la habitación
        habitacionAsignada.setDisponible(false);
        habitacionAsignada.setLimpieza(Limpieza.Limpia);

        System.out.println("Check-in realizado con éxito.");
    }
    // RN6.2
    public void realizarCheckIn(Reservacion r, Habitacion h) {
        // Asignar habitación a reservación
        r.setHabitacion(h);

        // Marcar habitación como ocupada
        h.setDisponible(false);

        // Crear objeto Estadia y guardarlo
        Estadia e = new Estadia(r, h);
        estadias.add(e);
    }
    // R6.3 & R8 ------------8------------
    public double registrarCheckOut(Estadia estadia) {

        if (!estadia.isActiva()) {
            System.out.println("La estadía ya fue finalizada.");
            return 0;
        }

        double total = 0;

        // 1. Costo por noches
        int noches = estadia.getFechaCheckIn().diasHasta(estadia.getFechaCheckOutProgramada());
        double precioNoche = estadia.getHabitacionAsignada().getPrecioPorNoche();
        total += noches * precioNoche;

        // 2. Servicios usados
        for (ServicioConsumido servicioConsumido : estadia.getServiciosConsumidos()) {
            total += servicioConsumido.getSubtotal();
        }

        // 3. Cambiar estado de habitación
        Habitacion h = estadia.getHabitacionAsignada();
        h.setDisponible(true);
        h.setLimpieza(Limpieza.Sucia);

        // 4. Finalizar estadía
        estadia.finalizar();

        System.out.println("Check-out realizado. Total a pagar: " + total);
        return total;
    }


    //------------------------7---------------------------//
    // R7 Registrar Consumo de Servicios Adicionales
    public void registrarConsumo(Estadia estadia, ServicioAdicional servicio, int cantidad) {
        if (!estadia.isActiva()) {
            System.out.println("La estadía ya ha sido finalizada. No se pueden registrar consumos.");
            return;
        }

        estadia.agregarConsumo(servicio, cantidad);

        System.out.println("Consumo registrado correctamente.");
    }
    
    //------------------------9---------------------------//
    // R9.1 Reporte Ocupacion
    public String reporteOcupacion() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== REPORTE DE OCUPACIÓN =====\n\n");

        sb.append("HABITACIONES OCUPADAS:\n");
        for (Habitacion h : habitaciones) {
            if (!h.getDisponible()) {
                sb.append("- Habitación ").append(h.getNumero())
                  .append(" (").append(h.getTipo()).append(")\n");
            }
        }

        sb.append("\nHABITACIONES DISPONIBLES (Limpias):\n");
        for (Habitacion h : habitaciones) {
            if (h.getDisponible() && h.getLimpieza() == Limpieza.Limpia) {
                sb.append("- Habitación ").append(h.getNumero())
                  .append(" (").append(h.getTipo()).append(")\n");
            }
        }

        sb.append("\nHABITACIONES SUCIAS:\n");
        for (Habitacion h : habitaciones) {
            if (h.getLimpieza() == Limpieza.Sucia) {
                sb.append("- Habitación ").append(h.getNumero())
                  .append(" (").append(h.getTipo()).append(")\n");
            }
        }

        sb.append("\nHABITACIONES EN LIMPIEZA:\n");
        for (Habitacion h : habitaciones) {
            if (h.getLimpieza() == Limpieza.EnLimpieza) {
                sb.append("- Habitación ").append(h.getNumero())
                  .append(" (").append(h.getTipo()).append(")\n");
            }
        }

        // Totales
        int ocupadas = 0, disponibles = 0, sucias = 0, enLimpieza = 0;

        for (Habitacion h : habitaciones) {
            if (!h.getDisponible()) ocupadas++;
            else if (h.getLimpieza() == Limpieza.Limpia) disponibles++;
            else if (h.getLimpieza() == Limpieza.Sucia) sucias++;
            else if (h.getLimpieza() == Limpieza.EnLimpieza) enLimpieza++;
        }

        sb.append("\n----- RESUMEN -----\n");
        sb.append("Ocupadas: ").append(ocupadas).append("\n");
        sb.append("Disponibles: ").append(disponibles).append("\n");
        sb.append("Sucias: ").append(sucias).append("\n");
        sb.append("En limpieza: ").append(enLimpieza).append("\n");

        return sb.toString();
    }
    // R9.2 Reporte Ingresos Generados
    public String reporteIngresos(Fecha inicio, Fecha fin) {
        StringBuilder sb = new StringBuilder();

        sb.append("===== REPORTE DE INGRESOS =====\n");
        sb.append("Desde: ").append(inicio).append("  Hasta: ").append(fin).append("\n");
        sb.append("--------------------------------\n\n");

        double ingresosHab = 0;
        double ingresosServ = 0;

        for (Estadia e : estadias) {

            // Solo estadías ya finalizadas
            if (e.isActiva()) continue;

            Fecha salida = e.getFechaCheckOutProgramada();

            // Dentro del rango
            boolean dentroRango =
                !salida.esAntesQue(inicio) &&
                !salida.esDespuesQue(fin);

            if (!dentroRango) continue;

            // 1. Habitaciones
            int noches = e.getFechaCheckIn().diasHasta(salida);
            if (noches < 1) noches = 1;

            double precioNoche = e.getHabitacionAsignada().getPrecioPorNoche();
            double totalHab = noches * precioNoche;
            ingresosHab += totalHab;

            sb.append("Estadía de ")
              .append(e.getReservacion().getHuesped().getNombres()).append(" ")
              .append(e.getReservacion().getHuesped().getApellidos())
              .append(": S/ ").append(totalHab).append("\n");

            // 2. Servicios
            for (ServicioConsumido sc : e.getServiciosConsumidos()) {
                ingresosServ += sc.getSubtotal();
            }
        }

        sb.append("\n--------------------------------\n");
        sb.append("Ingresos por habitaciones: S/ ").append(ingresosHab).append("\n");
        sb.append("Ingresos por servicios: S/ ").append(ingresosServ).append("\n");
        sb.append("--------------------------------\n");
        sb.append("TOTAL GENERAL: S/ ").append(ingresosHab + ingresosServ).append("\n");

        return sb.toString();
    }

    
    //------------------------10---------------------------//
    // R10 Sistema de login
    public Empleado autenticar(String usuario, String contrasena) {
        for (Empleado empleado : empleados) {
            if (empleado.getUsuario().equals(usuario) && empleado.getContrasena().equals(contrasena)) {
                empleadoLogueado = empleado;  // guardar sesión
                return empleado;
            }
        }
        return null; // credenciales incorrectas
    }

    public ServicioAdicional crearServicio(ServicioAdicional nuevoServ) {
        if(nuevoServ != null){
            serviciosAdicionales.add(nuevoServ);
            return nuevoServ;
        }
        return null;
    }
}
