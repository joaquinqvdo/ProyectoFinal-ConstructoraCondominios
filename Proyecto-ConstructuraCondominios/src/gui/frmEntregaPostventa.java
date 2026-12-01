package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmEntregaPostventa extends JFrame {

    private GestionSistema gestion;
    private Usuario usuario;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblVenta = new javax.swing.JLabel();
        lblVenta.setText("Contrato:");
        cboVenta = new javax.swing.JComboBox<>();
        lblDescripcion = new javax.swing.JLabel();
        lblDescripcion.setText("Observación de garantía:");
        txtDescripcion = new javax.swing.JTextField();
        btnEntregar = new javax.swing.JButton();
        btnEntregar.setText("Registrar entrega");
        btnRegistrar = new javax.swing.JButton();
        btnRegistrar.setText("Registrar observación");
        btnCerrar = new javax.swing.JButton();
        btnCerrar.setText("Cerrar observación");
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Código", "Contrato", "Cliente", "Observación", "Fecha", "Estado", "Solución"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblVenta)
                .addGap(8)
                .addComponent(cboVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblDescripcion)
                .addGap(8)
                .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnEntregar)
                .addGap(12)
                .addComponent(btnRegistrar)
                .addGap(12)
                .addComponent(btnCerrar)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVenta)
                    .addComponent(cboVenta)
                    .addComponent(lblDescripcion)
                    .addComponent(txtDescripcion)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEntregar)
                    .addComponent(btnRegistrar)
                    .addComponent(btnCerrar)
                )
                .addGap(10)
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmEntregaPostventa(GestionSistema gestion, Usuario usuario) {
        initComponents();
        this.gestion = gestion;
        this.usuario = usuario;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Entrega de Unidades y Postventa");
        setSize(1150, 700);
        setLocationRelativeTo(null);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowActivated(java.awt.event.WindowEvent e) {
                String anterior = (String)cboVenta.getSelectedItem();
                cboVenta.removeAllItems(); cargarVentas();
                utilitario.UtilGUI.restaurarSeleccion(cboVenta, anterior);
                listar();
            }
        });
        cargarVentas();
        btnEntregar.addActionListener(e -> entregar());
        btnRegistrar.addActionListener(e -> registrar());
        btnCerrar.addActionListener(e -> cerrar());
        listar();
    }

    private void cargarVentas(){
        gestion.actualizarEstados();
        String proyecto = usuario instanceof IngenieroResidente ? ((IngenieroResidente)usuario).getCodigoProyecto() : "";
        for(int i=0;i<gestion.getTotalVentas();i++){
            Venta v=gestion.getVentas()[i];
            if(proyecto.isEmpty() || v.getProyecto().getCodigo().equalsIgnoreCase(proyecto))
                cboVenta.addItem(v.getNumeroContrato()+" - "+v.getUnidad().getCodigo()+" - "+v.getEstado());
        }
    }
    private Venta ventaSeleccionada(){
        if(cboVenta.getSelectedItem()==null)return null;String s=cboVenta.getSelectedItem().toString();return gestion.buscarVenta(s.substring(0,s.indexOf(" - ")));
    }
    private void entregar(){
        Venta v=ventaSeleccionada();if(v==null)return;
        if(gestion.entregarUnidad(v.getNumeroContrato(),usuario.getUsuario())){
            JOptionPane.showMessageDialog(this,"Unidad entregada correctamente.");
            cboVenta.removeAllItems();cargarVentas();listar();
        }else JOptionPane.showMessageDialog(this,"No se puede entregar. La torre debe tener 100% de avance, la venta no debe tener saldo y debe pertenecer al proyecto asignado.");
    }
    private void registrar(){
        Venta v=ventaSeleccionada();if(v==null)return;
        if(UtilGUI.texto(txtDescripcion).isEmpty()){JOptionPane.showMessageDialog(this,"Ingrese la observación.");return;}
        ObservacionGarantia o=gestion.registrarObservacion(v.getNumeroContrato(),UtilGUI.texto(txtDescripcion),usuario.getUsuario());
        if(o!=null){JOptionPane.showMessageDialog(this,"Observación registrada: "+o.getCodigo());txtDescripcion.setText("");listar();}
        else JOptionPane.showMessageDialog(this,"Las observaciones solo se registran después de entregar la unidad.");
    }
    private void cerrar(){
        int f=tabla.getSelectedRow();if(f<0){JOptionPane.showMessageDialog(this,"Seleccione una observación.");return;}
        String codigo=modelo.getValueAt(f,0).toString();
        String solucion=JOptionPane.showInputDialog(this,"Ingrese la solución aplicada:");
        if(solucion!=null&&!solucion.trim().isEmpty()&&gestion.cerrarObservacion(codigo,solucion.trim(),usuario.getUsuario())){
            JOptionPane.showMessageDialog(this,"Observación cerrada.");listar();
        }
    }
    private void listar(){
        modelo.setRowCount(0);
        for(int i=0;i<gestion.getTotalObservaciones();i++){ObservacionGarantia o=gestion.getObservaciones()[i];
            if (!(usuario instanceof IngenieroResidente)
                    || !o.getVenta().getProyecto().getCodigo().equalsIgnoreCase(((IngenieroResidente)usuario).getCodigoProyecto())) continue;
            modelo.addRow(new Object[]{o.getCodigo(),o.getVenta().getNumeroContrato(),o.getVenta().getCliente().getNombreCompleto(),
                o.getDescripcion(),UtilGUI.fecha(o.getFechaRegistro()),o.isCerrada()?"Cerrada":"Pendiente",o.getSolucion()});}
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblVenta;
    private javax.swing.JComboBox<String> cboVenta;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JButton btnEntregar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
