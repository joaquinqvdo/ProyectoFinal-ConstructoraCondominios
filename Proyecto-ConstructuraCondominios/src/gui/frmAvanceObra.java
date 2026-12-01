package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmAvanceObra extends JFrame {

    private GestionSistema gestion;
    private Usuario usuario;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblProyecto = new javax.swing.JLabel();
        lblProyecto.setText("Proyecto asignado:");
        cboProyecto = new javax.swing.JComboBox<>();
        lblTorre = new javax.swing.JLabel();
        lblTorre.setText("Torre:");
        cboTorre = new javax.swing.JComboBox<>();
        cboTorre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"A", "B", "C", "D", "E"}));
        lblPartida = new javax.swing.JLabel();
        lblPartida.setText("Partida:");
        cboPartida = new javax.swing.JComboBox<>();
        cboPartida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Estructuras", "Albañilería", "Instalaciones", "Acabados"}));
        lblPorcentaje = new javax.swing.JLabel();
        lblPorcentaje.setText("Avance (%):");
        txtPorcentaje = new javax.swing.JTextField();
        txtPorcentaje.setText("0");
        btnRegistrar = new javax.swing.JButton();
        btnRegistrar.setText("Registrar / Actualizar avance");
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Proyecto", "Torre", "Partida", "Peso (%)", "Avance (%)"}) {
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
                .addComponent(lblTorre)
                .addGap(8)
                .addComponent(cboTorre, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblPartida)
                .addGap(8)
                .addComponent(cboPartida, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblPorcentaje)
                .addGap(8)
                .addComponent(txtPorcentaje, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnRegistrar)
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
                    .addComponent(lblTorre)
                    .addComponent(cboTorre)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPartida)
                    .addComponent(cboPartida)
                    .addComponent(lblPorcentaje)
                    .addComponent(txtPorcentaje)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                )
                .addGap(10)
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmAvanceObra(GestionSistema gestion, Usuario usuario) {
        initComponents();
        this.gestion = gestion;
        this.usuario = usuario;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Registro de Avance de Obra");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        if (usuario instanceof IngenieroResidente)
            cboProyecto.addItem(((IngenieroResidente) usuario).getCodigoProyecto());
        else
            for (int i = 0; i < gestion.getTotalProyectos(); i++)
                cboProyecto.addItem(gestion.getProyectos()[i].getCodigo());
        btnRegistrar.addActionListener(e -> registrar());
        cboProyecto.addActionListener(e -> { cargarTorres(); listar(); });
        cboTorre.addActionListener(e -> listar());
        cargarTorres();
        listar();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }

    private void cargarTorres() {
        String anterior = (String)cboTorre.getSelectedItem();
        cboTorre.removeAllItems();
        if (cboProyecto.getSelectedItem() == null) return;
        Proyecto proyecto = gestion.buscarProyecto(cboProyecto.getSelectedItem().toString());
        if (proyecto == null) return;
        for (int i = 0; i < proyecto.getCantidadTorres(); i++) cboTorre.addItem(proyecto.getTorres()[i].getCodigo());
        UtilGUI.restaurarSeleccion(cboTorre, anterior);
    }

    private void registrar(){
        try{
            double porcentaje=UtilGUI.numero(txtPorcentaje.getText());
            String p=cboProyecto.getSelectedItem().toString(),t=cboTorre.getSelectedItem().toString(),part=cboPartida.getSelectedItem().toString();
            if(gestion.registrarAvance(p,t,part,porcentaje,usuario.getUsuario())){
                JOptionPane.showMessageDialog(this,"Avance actualizado correctamente.");listar();
            }else JOptionPane.showMessageDialog(this,"No se pudo registrar. Verifique proyecto, torre y porcentaje (0 a 100).");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Ingrese un porcentaje válido.");}
    }
    private void listar(){
        modelo.setRowCount(0);if(cboProyecto.getSelectedItem()==null)return;
        Proyecto p=gestion.buscarProyecto(cboProyecto.getSelectedItem().toString());if(p==null)return;
        for(int i=0;i<p.getCantidadTorres();i++){
            Torre t=p.getTorres()[i];
            for(int j=0;j<t.getPartidas().length;j++){
                PartidaObra a=t.getPartidas()[j];
                modelo.addRow(new Object[]{p.getCodigo(),t.getCodigo(),a.getNombre(),a.getPeso(),a.getPorcentaje()});
            }
            modelo.addRow(new Object[]{"","Torre "+t.getCodigo(),"AVANCE PONDERADO","100",String.format("%.2f",t.calcularAvancePonderado())});
        }
    }

    private void recargarDatos() {
        String anterior = (String)cboProyecto.getSelectedItem();
        cboProyecto.removeAllItems();
        clases.Empleado actual = gestion.buscarEmpleadoUsuario(usuario.getUsuario());
        if (actual instanceof IngenieroResidente)
            cboProyecto.addItem(((IngenieroResidente)actual).getCodigoProyecto());
        UtilGUI.restaurarSeleccion(cboProyecto, anterior);
        cargarTorres(); listar();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JComboBox<String> cboProyecto;
    private javax.swing.JLabel lblTorre;
    private javax.swing.JComboBox<String> cboTorre;
    private javax.swing.JLabel lblPartida;
    private javax.swing.JComboBox<String> cboPartida;
    private javax.swing.JLabel lblPorcentaje;
    private javax.swing.JTextField txtPorcentaje;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
