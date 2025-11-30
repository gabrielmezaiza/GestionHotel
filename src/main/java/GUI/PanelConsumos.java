/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package GUI;

import gestion.Sistema;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.*;
/**
 *
 * @author gabriel
 */
public class PanelConsumos extends javax.swing.JPanel {
    private Sistema sistema;
    private DefaultTableModel serviciosTableModel;
    private List<Estadia> estadiasActivas = new ArrayList<>();

    /**
     * Creates new form panelEmpleados
     */
    public PanelConsumos(Sistema sistema) {
        this.sistema = sistema;
        initComponents();

        // configurar modelo de tabla y listeners
        agregarColumnasATabla();

        // spinner por defecto (cantidad)
        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(1, 1, 1000, 1));

        // cuando cambie la estadía seleccionada, recargo consumos
        cmbEstadiasActivas.addActionListener(e -> onEstadiaSeleccionada());

        // cargar datos iniciales
        cargarEstadiasActivas();
        cargarServicios();
    }
    

    // Agregar Columnas A Tabla
    private void agregarColumnasATabla() {
        serviciosTableModel = new DefaultTableModel();
        serviciosTableModel.addColumn("Servicio");
        serviciosTableModel.addColumn("Cantidad");
        serviciosTableModel.addColumn("Precio Unitario");
        serviciosTableModel.addColumn("Subtotal");

        tblServiciosConsumidos.setModel(serviciosTableModel);
    }
    // Cargar Estadias Activas
    void cargarEstadiasActivas() {
        estadiasActivas.clear();
        cmbEstadiasActivas.removeAllItems();

        if (sistema == null || sistema.getEstadias() == null) {
            return;
        }

        for (Estadia e : sistema.getEstadias()) {
            if (e.isActiva()) {
                estadiasActivas.add(e);
                // descripción amigable: "Hab 101 - DNI - Nombre Apellido"
                Habitacion h = e.getHabitacionAsignada();
                String hab = (h != null) ? String.valueOf(h.getNumero()) : "N/A";
                String huesped = e.getReservacion().getHuesped().getNombres()
                        + " " + e.getReservacion().getHuesped().getApellidos();
                String item = "Hab " + hab + " - " + huesped;
                cmbEstadiasActivas.addItem(item);
            }
        }

        // si no hay estadías activas, dejar un item informativo
        if (estadiasActivas.isEmpty()) {
            cmbEstadiasActivas.addItem("No hay estadías activas");
            cmbEstadiasActivas.setEnabled(false);
        } else {
            cmbEstadiasActivas.setEnabled(true);
        }

        // refrescar tabla (vaciar)
        serviciosTableModel.setRowCount(0);
    }

    // Cargar Servicios
    void cargarServicios() {
        cmbServicio.removeAllItems();

        // Necesitamos un getter en Sistema: getServiciosAdicionales()
        // Si no lo tienes, añadelo o coméntame y te muestro cómo.
        if (sistema != null && sistema.getServicios() != null) {
            for (ServicioAdicional s : sistema.getServicios()) {
                // mostrar nombre + precio para ayudar a identificar
                cmbServicio.addItem(s.getNombre() + " - S/ " + s.getPrecio());
            }
        }
    }
    // Cargar Tabla Servicios Consumidos
    private void cargarTablaServiciosConsumidos(Estadia e) {
        serviciosTableModel.setRowCount(0);
        if (e == null) return;

        for (ServicioConsumido sc : e.getServiciosConsumidos()) {
            String nombre = sc.getServicio().getNombre();
            int cantidad = sc.getCantidad();
            double precio = sc.getServicio().getPrecio();
            double subtotal = sc.getSubtotal();
            serviciosTableModel.addRow(new Object[]{nombre, cantidad, precio, subtotal});
        }
    }
    
    private void onEstadiaSeleccionada() {
        int idx = cmbEstadiasActivas.getSelectedIndex();
        if (idx < 0 || idx >= estadiasActivas.size()) {
            serviciosTableModel.setRowCount(0);
            return;
        }
        Estadia e = estadiasActivas.get(idx);
        cargarTablaServiciosConsumidos(e);
    }

    private ServicioAdicional buscarServicioPorTexto(String texto) {
        if (texto == null || texto.isEmpty() || sistema == null) return null;

        // suponemos formato "nombre - S/ precio" -> extraer nombre antes del ' - '
        String nombre = texto.split(" - ")[0];

        // requiere getter getServiciosAdicionales() en Sistema
        try {
            for (ServicioAdicional s : sistema.getServicios()) {
                if (s.getNombre().equalsIgnoreCase(nombre)) return s;
            }
        } catch (Exception ex) {
            System.out.println("[DEBUG] buscarServicioPorTexto(): no existe getter servicios en Sistema");
        }
        return null;
    }
    
    // Limpiar Campos
    private void limpiarCampos() {
        tblServiciosConsumidos.clearSelection();
        jSpinner1.setValue(1);

        if (cmbEstadiasActivas.getItemCount() > 0) {
            cmbEstadiasActivas.setSelectedIndex(0);
        }
        if (cmbServicio.getItemCount() > 0) {
            cmbServicio.setSelectedIndex(0);
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPane = new javax.swing.JScrollPane();
        tblServiciosConsumidos = new javax.swing.JTable();
        labEstadia = new javax.swing.JLabel();
        cmbEstadiasActivas = new javax.swing.JComboBox<>();
        btCheckIn = new javax.swing.JButton();
        cmbServicio = new javax.swing.JComboBox<>();
        labServicio = new javax.swing.JLabel();
        labServicio1 = new javax.swing.JLabel();
        jSpinner1 = new javax.swing.JSpinner();

        setMinimumSize(new java.awt.Dimension(743, 524));

        tblServiciosConsumidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Servicio", "Cantidad", "Precio Unitario", "Subtotal"
            }
        ));
        ScrollPane.setViewportView(tblServiciosConsumidos);

        labEstadia.setText("Estadía:");

        cmbEstadiasActivas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione estadía" }));
        cmbEstadiasActivas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbEstadiasActivasActionPerformed(evt);
            }
        });

        btCheckIn.setText("Agregar Consumo");
        btCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCheckInActionPerformed(evt);
            }
        });

        cmbServicio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione servicio" }));
        cmbServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbServicioActionPerformed(evt);
            }
        });

        labServicio.setText("Servicio");

        labServicio1.setText("Cantidad");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 518, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(cmbEstadiasActivas, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(btCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(labServicio1)
                                .addGap(18, 18, 18)
                                .addComponent(jSpinner1))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(labEstadia)
                                    .addComponent(labServicio))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(206, 206, 206)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labEstadia)
                    .addComponent(cmbEstadiasActivas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labServicio)
                    .addComponent(cmbServicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labServicio1))
                .addGap(20, 20, 20)
                .addComponent(btCheckIn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btCheckInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCheckInActionPerformed
        // validar estadía seleccionada (usamos el combo)
        int idx = cmbEstadiasActivas.getSelectedIndex();
        if (idx < 0 || idx >= estadiasActivas.size()) {
            JOptionPane.showMessageDialog(this, "Seleccione una estadía activa válida.");
            return;
        }
        Estadia estadia = estadiasActivas.get(idx);

        // validar servicio
        String servicioTexto = (String) cmbServicio.getSelectedItem();
        ServicioAdicional servicio = buscarServicioPorTexto(servicioTexto);
        if (servicio == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un servicio válido.");
            return;
        }

        // cantidad
        int cantidad = 1;
        try {
            cantidad = (int) jSpinner1.getValue();
            if (cantidad <= 0) {
                throw new NumberFormatException();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida.");
            return;
        }

        // registrar consumo en la estadía
        estadia.agregarConsumo(servicio, cantidad);

        // refrescar tabla de consumos
        cargarTablaServiciosConsumidos(estadia);

        JOptionPane.showMessageDialog(this, "Consumo agregado correctamente.");

        limpiarCampos();
        }

        // Busca habitación por número (helper)
        private Habitacion buscarHabitacionPorNumero(int numero) {
        if (sistema == null || sistema.getHabitaciones() == null) {
            return null;
        }
        for (Habitacion h : sistema.getHabitaciones()) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }//GEN-LAST:event_btCheckInActionPerformed

    private void cmbEstadiasActivasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEstadiasActivasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbEstadiasActivasActionPerformed

    private void cmbServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbServicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbServicioActionPerformed

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane ScrollPane;
    private javax.swing.JButton btCheckIn;
    private javax.swing.JComboBox<String> cmbEstadiasActivas;
    private javax.swing.JComboBox<String> cmbServicio;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JLabel labEstadia;
    private javax.swing.JLabel labServicio;
    private javax.swing.JLabel labServicio1;
    private javax.swing.JTable tblServiciosConsumidos;
    // End of variables declaration//GEN-END:variables
}
