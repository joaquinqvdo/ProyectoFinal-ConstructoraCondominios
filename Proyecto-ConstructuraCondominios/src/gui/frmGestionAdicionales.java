package gui;

import clases.Adicional;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmGestionAdicionales extends JFrame {

    private GestionSistema gestion;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblProyecto = new javax.swing.JLabel();
        lblProyecto.setText("Proyecto:");
        cboProyecto = new javax.swing.JComboBox<>();
        lblCodigo = new javax.swing.JLabel();
        lblCodigo.setText("Código:");
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        lblNombre.setText("Nombre:");
        txtNombre = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        lblPrecio.setText("Precio:");
        txtPrecio = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        lblCantidad.setText("Cantidad disponible:");
        txtCantidad = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnRegistrar.setText("Registrar");
        btnActualizar = new javax.swing.JButton();
        btnActualizar.setText("Actualizar");
        btnEliminar = new javax.swing.JButton();
        btnEliminar.setText("Eliminar");
        btnLimpiar = new javax.swing.JButton();
        btnLimpiar.setText("Limpiar");
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Código", "Proyecto", "Nombre", "Precio", "Cantidad disponible"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblProyecto)
                .addGap(8)
                .addComponent(cboProyecto, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblCodigo)
                .addGap(8)
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblNombre)
                .addGap(8)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblPrecio)
                .addGap(8)
                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblCantidad)
                .addGap(8)
                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnRegistrar)
                .addGap(12)
                .addComponent(btnActualizar)
                .addGap(12)
                .addComponent(btnEliminar)
                .addGap(12)
                .addComponent(btnLimpiar)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProyecto)
                    .addComponent(cboProyecto)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre)
                    .addComponent(lblPrecio)
                    .addComponent(txtPrecio)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCantidad)
                    .addComponent(txtCantidad)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnActualizar)
                    .addComponent(btnEliminar)
                    .addComponent(btnLimpiar)
                )
                .addGap(10)
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmGestionAdicionales(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Gestión de Adicionales");
        setSize(950, 620);
        setLocationRelativeTo(null);
        for (int i = 0; i < gestion.getTotalProyectos(); i++)
            cboProyecto.addItem(gestion.getProyectos()[i].getCodigo());
        btnRegistrar.addActionListener(e -> guardar(false));
        btnActualizar.addActionListener(e -> guardar(true));
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) navegar(); });
        listar();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }

    private void guardar(boolean actualizar){try{String cod=UtilGUI.texto(txtCodigo),nom=UtilGUI.texto(txtNombre);double precio=UtilGUI.numero(txtPrecio.getText());int cant=UtilGUI.entero(txtCantidad.getText());
        if(cod.isEmpty()||nom.isEmpty()||precio<=0||cant<0)throw new Exception("Revise los campos.");
        Adicional ad=new Adicional(cod,nom,precio,cant,cboProyecto.getSelectedItem().toString());
        boolean ok=actualizar?gestion.actualizarAdicional(ad):gestion.registrarAdicional(ad);
        if(ok){JOptionPane.showMessageDialog(this,actualizar?"Adicional actualizado.":"Adicional registrado.");listar();limpiar();}else JOptionPane.showMessageDialog(this,"No se pudo guardar. Verifique código y proyecto.");
    }catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}}
    private void eliminar(){
        if (UtilGUI.texto(txtCodigo).isEmpty()) { JOptionPane.showMessageDialog(this,"Seleccione un registro para eliminar."); return; }
        if (!UtilGUI.confirmar(this, "¿Desea eliminar el registro " + UtilGUI.texto(txtCodigo) + "?")) return;
if(gestion.eliminarAdicional(UtilGUI.texto(txtCodigo))){JOptionPane.showMessageDialog(this,"Adicional eliminado.");listar();limpiar();}else JOptionPane.showMessageDialog(this,"No se puede eliminar un adicional asociado a paquetes o ventas, o que no existe.");}
    private void listar(){modelo.setRowCount(0);for(int i=0;i<gestion.getTotalAdicionales();i++){Adicional a=gestion.getAdicionales()[i];modelo.addRow(new Object[]{a.getCodigo(),a.getCodigoProyecto(),a.getNombre(),a.getPrecio(),a.getCantidadDisponible()});}}
    private void navegar(){
        int f=tabla.getSelectedRow();if(f<0)return;
        txtCodigo.setText(modelo.getValueAt(f,0).toString());cboProyecto.setSelectedItem(modelo.getValueAt(f,1).toString());
        txtNombre.setText(modelo.getValueAt(f,2).toString());txtPrecio.setText(modelo.getValueAt(f,3).toString());
        txtCantidad.setText(modelo.getValueAt(f,4).toString());
    }
    private void limpiar(){txtCodigo.setText("");txtNombre.setText("");txtPrecio.setText("");txtCantidad.setText("");}

    private void recargarDatos() {
        String anterior = (String)cboProyecto.getSelectedItem();
        cboProyecto.removeAllItems();
        for (int i = 0; i < gestion.getTotalProyectos(); i++) {
            clases.Proyecto proyecto = gestion.getProyectos()[i];
            cboProyecto.addItem(proyecto.getCodigo());
        }
        utilitario.UtilGUI.restaurarSeleccion(cboProyecto, anterior);
        listar();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JComboBox<String> cboProyecto;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
