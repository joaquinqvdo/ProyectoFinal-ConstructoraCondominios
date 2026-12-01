package gui;

import clases.Proyecto;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmGestionProyectos extends JFrame {

    private GestionSistema gestion;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblCodigo = new javax.swing.JLabel();
        lblCodigo.setText("Código:");
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        lblNombre.setText("Nombre del condominio:");
        txtNombre = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        lblDireccion.setText("Dirección:");
        txtDireccion = new javax.swing.JTextField();
        lblDistrito = new javax.swing.JLabel();
        lblDistrito.setText("Distrito:");
        txtDistrito = new javax.swing.JTextField();
        lblTorres = new javax.swing.JLabel();
        lblTorres.setText("Cantidad de torres:");
        txtTorres = new javax.swing.JTextField();
        txtTorres.setText("2");
        lblPisos = new javax.swing.JLabel();
        lblPisos.setText("Pisos por torre:");
        txtPisos = new javax.swing.JTextField();
        txtPisos.setText("8");
        lblFecha = new javax.swing.JLabel();
        lblFecha.setText("Fecha entrega (AAAA-MM-DD):");
        txtFecha = new javax.swing.JTextField();
        txtFecha.setText("2027-12-31");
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
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Código", "Proyecto", "Dirección", "Distrito", "Torres", "Pisos", "Entrega"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblCodigo)
                .addGap(8)
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblNombre)
                .addGap(8)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblDireccion)
                .addGap(8)
                .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblDistrito)
                .addGap(8)
                .addComponent(txtDistrito, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblTorres)
                .addGap(8)
                .addComponent(txtTorres, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblPisos)
                .addGap(8)
                .addComponent(txtPisos, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblFecha)
                .addGap(8)
                .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDireccion)
                    .addComponent(txtDireccion)
                    .addComponent(lblDistrito)
                    .addComponent(txtDistrito)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTorres)
                    .addComponent(txtTorres)
                    .addComponent(lblPisos)
                    .addComponent(txtPisos)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha)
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

public frmGestionProyectos(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Gestión de Proyectos");
        setSize(1050, 620);
        setLocationRelativeTo(null);
        btnRegistrar.addActionListener(e -> guardar(false));
        btnActualizar.addActionListener(e -> guardar(true));
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) navegar(); });
        listar();
        utilitario.UtilGUI.alActivar(this, () -> listar());
    }


    private Proyecto crear() throws Exception {
        if (UtilGUI.texto(txtCodigo).isEmpty() || UtilGUI.texto(txtNombre).isEmpty()
                || UtilGUI.texto(txtDireccion).isEmpty() || UtilGUI.texto(txtDistrito).isEmpty())
            throw new Exception("Complete los campos obligatorios.");
        java.util.Date fecha = UtilGUI.fechaEntrada(UtilGUI.texto(txtFecha));
        int torres=UtilGUI.entero(txtTorres.getText()), pisos=UtilGUI.entero(txtPisos.getText());
        if(torres<1 || torres>10 || pisos<1 || pisos>30) throw new Exception("Revise la cantidad de torres y pisos.");
        return new Proyecto(UtilGUI.texto(txtCodigo),UtilGUI.texto(txtNombre),UtilGUI.texto(txtDireccion),
                UtilGUI.texto(txtDistrito),torres,pisos,fecha);
    }

    private void guardar(boolean actualizar) {
        try {
            Proyecto p=crear();
            boolean ok=actualizar?gestion.actualizarProyecto(p):gestion.registrarProyecto(p);
            if(ok){JOptionPane.showMessageDialog(this,actualizar?"Proyecto actualizado.":"Proyecto registrado.");listar();limpiar();}
            else JOptionPane.showMessageDialog(this,"No se pudo guardar. Verifique el código.");
        } catch(Exception ex){JOptionPane.showMessageDialog(this,"Datos inválidos: "+ex.getMessage());}
    }
    private void eliminar(){
        if (UtilGUI.texto(txtCodigo).isEmpty()) { JOptionPane.showMessageDialog(this,"Seleccione un registro para eliminar."); return; }
        if (!UtilGUI.confirmar(this, "¿Desea eliminar el registro " + UtilGUI.texto(txtCodigo) + "?")) return;

        if(gestion.eliminarProyecto(UtilGUI.texto(txtCodigo))){JOptionPane.showMessageDialog(this,"Proyecto eliminado.");listar();limpiar();}
        else JOptionPane.showMessageDialog(this,"No se puede eliminar: el proyecto tiene ventas, ingenieros, adicionales o paquetes asociados, o no existe.");
    }
    private void listar(){
        modelo.setRowCount(0);
        for(int i=0;i<gestion.getTotalProyectos();i++){
            Proyecto p=gestion.getProyectos()[i];
            modelo.addRow(new Object[]{p.getCodigo(),p.getNombre(),p.getDireccion(),p.getDistrito(),
                p.getCantidadTorres(),p.getCantidadPisos(),UtilGUI.fecha(p.getFechaEntrega())});
        }
    }
    private void navegar(){
        int f=tabla.getSelectedRow(); if(f<0)return;
        txtCodigo.setText(modelo.getValueAt(f,0).toString());txtNombre.setText(modelo.getValueAt(f,1).toString());
        txtDireccion.setText(modelo.getValueAt(f,2).toString());txtDistrito.setText(modelo.getValueAt(f,3).toString());
        txtTorres.setText(modelo.getValueAt(f,4).toString());txtPisos.setText(modelo.getValueAt(f,5).toString());
        Proyecto p=gestion.buscarProyecto(txtCodigo.getText());txtFecha.setText(new SimpleDateFormat("yyyy-MM-dd").format(p.getFechaEntrega()));
    }
    private void limpiar(){txtCodigo.setText("");txtNombre.setText("");txtDireccion.setText("");txtDistrito.setText("");txtTorres.setText("2");txtPisos.setText("8");txtFecha.setText("2027-12-31");}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JLabel lblDistrito;
    private javax.swing.JTextField txtDistrito;
    private javax.swing.JLabel lblTorres;
    private javax.swing.JTextField txtTorres;
    private javax.swing.JLabel lblPisos;
    private javax.swing.JTextField txtPisos;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
