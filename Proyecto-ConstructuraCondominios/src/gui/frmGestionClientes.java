package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmGestionClientes extends JFrame {

    private GestionSistema gestion;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblDni = new javax.swing.JLabel();
        lblDni.setText("DNI:");
        txtDni = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        lblNombres.setText("Nombres:");
        txtNombres = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        lblApellidos.setText("Apellidos:");
        txtApellidos = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        lblEstado.setText("Estado civil:");
        cboEstado = new javax.swing.JComboBox<>();
        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Soltero", "Casado", "Divorciado", "Viudo"}));
        lblDniConyuge = new javax.swing.JLabel();
        lblDniConyuge.setText("DNI cónyuge:");
        txtDniConyuge = new javax.swing.JTextField();
        lblNombreConyuge = new javax.swing.JLabel();
        lblNombreConyuge.setText("Nombre cónyuge:");
        txtNombreConyuge = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        lblTelefono.setText("Teléfono:");
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        lblCorreo.setText("Correo electrónico:");
        txtCorreo = new javax.swing.JTextField();
        lblIngreso = new javax.swing.JLabel();
        lblIngreso.setText("Ingreso mensual familiar:");
        txtIngreso = new javax.swing.JTextField();
        lblModalidad = new javax.swing.JLabel();
        lblModalidad.setText("Modalidad de compra:");
        cboModalidad = new javax.swing.JComboBox<>();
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
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"DNI", "Nombres", "Apellidos", "Estado civil", "Teléfono", "Correo", "Ingreso familiar", "Modalidad"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblDni)
                .addGap(8)
                .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblNombres)
                .addGap(8)
                .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblApellidos)
                .addGap(8)
                .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblEstado)
                .addGap(8)
                .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblDniConyuge)
                .addGap(8)
                .addComponent(txtDniConyuge, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblNombreConyuge)
                .addGap(8)
                .addComponent(txtNombreConyuge, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblTelefono)
                .addGap(8)
                .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblCorreo)
                .addGap(8)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblIngreso)
                .addGap(8)
                .addComponent(txtIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblModalidad)
                .addGap(8)
                .addComponent(cboModalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(lblDni)
                    .addComponent(txtDni)
                    .addComponent(lblNombres)
                    .addComponent(txtNombres)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblApellidos)
                    .addComponent(txtApellidos)
                    .addComponent(lblEstado)
                    .addComponent(cboEstado)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDniConyuge)
                    .addComponent(txtDniConyuge)
                    .addComponent(lblNombreConyuge)
                    .addComponent(txtNombreConyuge)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono)
                    .addComponent(lblCorreo)
                    .addComponent(txtCorreo)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIngreso)
                    .addComponent(txtIngreso)
                    .addComponent(lblModalidad)
                    .addComponent(cboModalidad)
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

public frmGestionClientes(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Gestión de Clientes");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        for (int i = 0; i < gestion.getModalidadesCompra().length; i++)
            cboModalidad.addItem(gestion.getModalidadesCompra()[i].getNombre());
        btnRegistrar.addActionListener(e -> guardar(false));
        btnActualizar.addActionListener(e -> guardar(true));
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        cboEstado.addActionListener(e -> camposConyuge());
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) navegar(); });
        listar();
        camposConyuge();
        utilitario.UtilGUI.alActivar(this, () -> listar());
    }

    private void camposConyuge(){boolean casado=cboEstado.getSelectedItem().toString().equals("Casado");txtDniConyuge.setEnabled(casado);txtNombreConyuge.setEnabled(casado);}
    private Cliente crear()throws Exception{
        String dni=UtilGUI.texto(txtDni),n=UtilGUI.texto(txtNombres),a=UtilGUI.texto(txtApellidos);
        if(!dni.matches("[0-9]{8}")||n.isEmpty()||a.isEmpty())throw new Exception("DNI, nombres y apellidos son obligatorios. El DNI debe tener 8 dígitos.");
        if(!UtilGUI.texto(txtTelefono).matches("[0-9]{9}"))throw new Exception("Ingrese un teléfono de 9 dígitos.");
        if(!UtilGUI.texto(txtCorreo).matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+"))throw new Exception("Ingrese un correo válido.");
        double ingreso=UtilGUI.numero(txtIngreso.getText());if(ingreso<=0)throw new Exception("El ingreso familiar debe ser mayor que cero.");
        boolean casado=cboEstado.getSelectedItem().toString().equals("Casado");
        if(casado&&(UtilGUI.texto(txtDniConyuge).isEmpty()||UtilGUI.texto(txtNombreConyuge).isEmpty()))throw new Exception("Ingrese los datos del cónyuge.");
        if(casado&&!UtilGUI.texto(txtDniConyuge).matches("[0-9]{8}"))throw new Exception("El DNI del cónyuge debe tener 8 dígitos.");
        if(casado&&dni.equals(UtilGUI.texto(txtDniConyuge)))throw new Exception("El DNI del cónyuge debe ser diferente al del cliente.");
        ModalidadCompra m=null;
        String modalidad=cboModalidad.getSelectedItem().toString();
        for(int i=0;i<gestion.getModalidadesCompra().length;i++){
            if(gestion.getModalidadesCompra()[i].getNombre().equals(modalidad)){
                m=gestion.getModalidadesCompra()[i];
            }
        }
        if(m==null)throw new Exception("Seleccione una modalidad de compra.");
        return new Cliente(dni,n,a,cboEstado.getSelectedItem().toString(),casado?UtilGUI.texto(txtDniConyuge):"",
                casado?UtilGUI.texto(txtNombreConyuge):"",UtilGUI.texto(txtTelefono),UtilGUI.texto(txtCorreo),ingreso,m);
    }
    private void guardar(boolean actualizar){try{Cliente c=crear();boolean ok=actualizar?gestion.actualizarCliente(c):gestion.registrarCliente(c);
        if(ok){JOptionPane.showMessageDialog(this,actualizar?"Cliente actualizado.":"Cliente registrado.");listar();limpiar();}
        else JOptionPane.showMessageDialog(this,"No se pudo guardar. Verifique si el DNI ya existe.");}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}}
    private void eliminar(){
        if (UtilGUI.texto(txtDni).isEmpty()) { JOptionPane.showMessageDialog(this,"Seleccione un registro para eliminar."); return; }
        if (!UtilGUI.confirmar(this, "¿Desea eliminar el registro " + UtilGUI.texto(txtDni) + "?")) return;
if(gestion.eliminarCliente(UtilGUI.texto(txtDni))){JOptionPane.showMessageDialog(this,"Cliente eliminado.");listar();limpiar();}else JOptionPane.showMessageDialog(this,"No se puede eliminar un cliente que tiene ventas.");}
    private void listar(){modelo.setRowCount(0);for(int i=0;i<gestion.getTotalClientes();i++){Cliente c=gestion.getClientes()[i];modelo.addRow(new Object[]{c.getDni(),c.getNombres(),c.getApellidos(),c.getEstadoCivil(),c.getTelefono(),c.getCorreo(),c.getIngresoMensualFamiliar(),c.getModalidadCompra().getNombre()});}}
    private void navegar(){int f=tabla.getSelectedRow();if(f<0)return;Cliente c=gestion.buscarCliente(modelo.getValueAt(f,0).toString());txtDni.setText(c.getDni());txtNombres.setText(c.getNombres());txtApellidos.setText(c.getApellidos());cboEstado.setSelectedItem(c.getEstadoCivil());txtDniConyuge.setText(c.getDniConyuge());txtNombreConyuge.setText(c.getNombreConyuge());txtTelefono.setText(c.getTelefono());txtCorreo.setText(c.getCorreo());txtIngreso.setText(String.valueOf(c.getIngresoMensualFamiliar()));cboModalidad.setSelectedItem(c.getModalidadCompra().getNombre());camposConyuge();}
    private void limpiar(){txtDni.setText("");txtNombres.setText("");txtApellidos.setText("");txtDniConyuge.setText("");txtNombreConyuge.setText("");txtTelefono.setText("");txtCorreo.setText("");txtIngreso.setText("");cboEstado.setSelectedIndex(0);cboModalidad.setSelectedIndex(0);}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblDni;
    private javax.swing.JTextField txtDni;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JLabel lblDniConyuge;
    private javax.swing.JTextField txtDniConyuge;
    private javax.swing.JLabel lblNombreConyuge;
    private javax.swing.JTextField txtNombreConyuge;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JLabel lblIngreso;
    private javax.swing.JTextField txtIngreso;
    private javax.swing.JLabel lblModalidad;
    private javax.swing.JComboBox<String> cboModalidad;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
