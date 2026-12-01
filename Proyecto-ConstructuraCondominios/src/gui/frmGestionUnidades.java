package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmGestionUnidades extends JFrame {

    private GestionSistema gestion;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblProyecto = new javax.swing.JLabel();
        lblProyecto.setText("Proyecto:");
        cboProyecto = new javax.swing.JComboBox<>();
        lblCodigo = new javax.swing.JLabel();
        lblCodigo.setText("Código unidad:");
        txtCodigo = new javax.swing.JTextField();
        lblTorre = new javax.swing.JLabel();
        lblTorre.setText("Torre:");
        txtTorre = new javax.swing.JTextField();
        txtTorre.setText("A");
        lblPiso = new javax.swing.JLabel();
        lblPiso.setText("Piso:");
        txtPiso = new javax.swing.JTextField();
        txtPiso.setText("3");
        lblTipo = new javax.swing.JLabel();
        lblTipo.setText("Tipo:");
        cboTipo = new javax.swing.JComboBox<>();
        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Flat", "Dúplex", "Penthouse"}));
        lblTechada = new javax.swing.JLabel();
        lblTechada.setText("Área techada (m²):");
        txtTechada = new javax.swing.JTextField();
        txtTechada.setText("80");
        lblLibre = new javax.swing.JLabel();
        lblLibre.setText("Área libre / terraza (m²):");
        txtLibre = new javax.swing.JTextField();
        txtLibre.setText("0");
        lblDormitorios = new javax.swing.JLabel();
        lblDormitorios.setText("Dormitorios:");
        txtDormitorios = new javax.swing.JTextField();
        txtDormitorios.setText("3");
        lblVista = new javax.swing.JLabel();
        lblVista.setText("Vista:");
        cboVista = new javax.swing.JComboBox<>();
        cboVista.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Exterior", "Interior"}));
        lblPrecioM2 = new javax.swing.JLabel();
        lblPrecioM2.setText("Precio base por m²:");
        txtPrecioM2 = new javax.swing.JTextField();
        txtPrecioM2.setText("5000");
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
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Código", "Torre", "Piso", "Tipo", "Área techada", "Área libre", "Dormitorios", "Vista", "Precio calculado", "Estado"}) {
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
                .addComponent(lblTorre)
                .addGap(8)
                .addComponent(txtTorre, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblPiso)
                .addGap(8)
                .addComponent(txtPiso, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblTipo)
                .addGap(8)
                .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblTechada)
                .addGap(8)
                .addComponent(txtTechada, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblLibre)
                .addGap(8)
                .addComponent(txtLibre, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblDormitorios)
                .addGap(8)
                .addComponent(txtDormitorios, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblVista)
                .addGap(8)
                .addComponent(cboVista, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblPrecioM2)
                .addGap(8)
                .addComponent(txtPrecioM2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(lblTorre)
                    .addComponent(txtTorre)
                    .addComponent(lblPiso)
                    .addComponent(txtPiso)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(cboTipo)
                    .addComponent(lblTechada)
                    .addComponent(txtTechada)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLibre)
                    .addComponent(txtLibre)
                    .addComponent(lblDormitorios)
                    .addComponent(txtDormitorios)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVista)
                    .addComponent(cboVista)
                    .addComponent(lblPrecioM2)
                    .addComponent(txtPrecioM2)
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

public frmGestionUnidades(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Gestión de Unidades Inmobiliarias");
        setSize(1150, 680);
        setLocationRelativeTo(null);
        for (int i = 0; i < gestion.getTotalProyectos(); i++)
            cboProyecto.addItem(gestion.getProyectos()[i].getCodigo());
        cboProyecto.addActionListener(e -> listar());
        btnRegistrar.addActionListener(e -> guardar(false));
        btnActualizar.addActionListener(e -> guardar(true));
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) navegar(); });
        listar();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }


    private UnidadInmobiliaria crear() throws Exception{
        String codigo=UtilGUI.texto(txtCodigo),torre=UtilGUI.texto(txtTorre);
        int piso=UtilGUI.entero(txtPiso.getText()),dorm=UtilGUI.entero(txtDormitorios.getText());
        double tech=UtilGUI.numero(txtTechada.getText()),libre=UtilGUI.numero(txtLibre.getText()),m2=UtilGUI.numero(txtPrecioM2.getText());
        Proyecto p=gestion.buscarProyecto(cboProyecto.getSelectedItem().toString());
        if(codigo.isEmpty()||torre.isEmpty()||tech<=0||m2<=0||piso<=0||dorm<=0||libre<0)throw new Exception("Revise los datos de la unidad.");
        if(p.buscarTorre(torre)==null)throw new Exception("La torre no existe en el proyecto.");
        if(piso>p.getCantidadPisos())throw new Exception("El piso supera los pisos del proyecto.");
        String vista=cboVista.getSelectedItem().toString(),tipo=cboTipo.getSelectedItem().toString();
        if(tipo.equals("Flat"))return new Flat(codigo,torre,piso,tech,libre,dorm,vista,m2);
        if(tipo.equals("Dúplex"))return new Duplex(codigo,torre,piso,tech,libre,dorm,vista,m2);
        return new Penthouse(codigo,torre,piso,tech,libre,dorm,vista,m2);
    }
    private void guardar(boolean actualizar){
        try{
            UnidadInmobiliaria u=crear();String cp=cboProyecto.getSelectedItem().toString();
            boolean ok=actualizar?gestion.actualizarUnidad(cp,u):gestion.registrarUnidad(cp,u);
            if(ok){JOptionPane.showMessageDialog(this,actualizar?"Unidad actualizada.":"Unidad registrada.");listar();limpiar();}
            else JOptionPane.showMessageDialog(this,"No se pudo guardar. Verifique código duplicado o estado de la unidad.");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}
    }
    private void eliminar(){
        if (UtilGUI.texto(txtCodigo).isEmpty()) { JOptionPane.showMessageDialog(this,"Seleccione un registro para eliminar."); return; }
        if (!UtilGUI.confirmar(this, "¿Desea eliminar el registro " + UtilGUI.texto(txtCodigo) + "?")) return;

        if(gestion.eliminarUnidad(cboProyecto.getSelectedItem().toString(),UtilGUI.texto(txtCodigo))){JOptionPane.showMessageDialog(this,"Unidad eliminada.");listar();limpiar();}
        else JOptionPane.showMessageDialog(this,"Solo se pueden eliminar unidades disponibles.");
    }
    private void listar(){
        modelo.setRowCount(0);if(cboProyecto.getSelectedItem()==null)return;
        Proyecto p=gestion.buscarProyecto(cboProyecto.getSelectedItem().toString());
        if(p==null)return;
        for(int i=0;i<p.getTotalUnidades();i++){
            UnidadInmobiliaria u=p.getUnidades()[i];
            modelo.addRow(new Object[]{u.getCodigo(),u.getTorre(),u.getPiso(),u.getTipo(),u.getAreaTechada(),u.getAreaLibre(),
                u.getDormitorios(),u.getVista(),String.format("%.2f",u.calcularPrecio()),u.getEstado()});
        }
    }
    private void navegar(){
        int f=tabla.getSelectedRow();if(f<0)return;
        txtCodigo.setText(modelo.getValueAt(f,0).toString());txtTorre.setText(modelo.getValueAt(f,1).toString());
        txtPiso.setText(modelo.getValueAt(f,2).toString());cboTipo.setSelectedItem(modelo.getValueAt(f,3).toString());
        txtTechada.setText(modelo.getValueAt(f,4).toString());txtLibre.setText(modelo.getValueAt(f,5).toString());
        txtDormitorios.setText(modelo.getValueAt(f,6).toString());cboVista.setSelectedItem(modelo.getValueAt(f,7).toString());
        Proyecto p=gestion.buscarProyecto(cboProyecto.getSelectedItem().toString());
        UnidadInmobiliaria u=p.buscarUnidad(txtCodigo.getText());txtPrecioM2.setText(String.valueOf(u.getPrecioBaseM2()));
    }
    private void limpiar(){txtCodigo.setText("");txtTorre.setText("A");txtPiso.setText("3");txtTechada.setText("80");txtLibre.setText("0");txtDormitorios.setText("3");txtPrecioM2.setText("5000");}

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
    private javax.swing.JLabel lblTorre;
    private javax.swing.JTextField txtTorre;
    private javax.swing.JLabel lblPiso;
    private javax.swing.JTextField txtPiso;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel lblTechada;
    private javax.swing.JTextField txtTechada;
    private javax.swing.JLabel lblLibre;
    private javax.swing.JTextField txtLibre;
    private javax.swing.JLabel lblDormitorios;
    private javax.swing.JTextField txtDormitorios;
    private javax.swing.JLabel lblVista;
    private javax.swing.JComboBox<String> cboVista;
    private javax.swing.JLabel lblPrecioM2;
    private javax.swing.JTextField txtPrecioM2;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
