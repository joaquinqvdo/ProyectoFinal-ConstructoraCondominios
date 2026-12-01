package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmGestionPersonal extends JFrame {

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
        lblUsuario = new javax.swing.JLabel();
        lblUsuario.setText("Usuario:");
        txtUsuario = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        lblClave.setText("Contraseña:");
        txtClave = new javax.swing.JPasswordField();
        lblRol = new javax.swing.JLabel();
        lblRol.setText("Rol:");
        cboRol = new javax.swing.JComboBox<>();
        cboRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Administrador", "Asesor Inmobiliario", "Ingeniero Residente"}));
        lblCip = new javax.swing.JLabel();
        lblCip.setText("CIP (solo ingeniero):");
        txtCip = new javax.swing.JTextField();
        lblProyecto = new javax.swing.JLabel();
        lblProyecto.setText("Proyecto a cargo:");
        cboProyecto = new javax.swing.JComboBox<>();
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
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP", "Proyecto"}) {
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
                .addComponent(lblUsuario)
                .addGap(8)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblClave)
                .addGap(8)
                .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblRol)
                .addGap(8)
                .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblCip)
                .addGap(8)
                .addComponent(txtCip, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblProyecto)
                .addGap(8)
                .addComponent(cboProyecto, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(lblUsuario)
                    .addComponent(txtUsuario)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblClave)
                    .addComponent(txtClave)
                    .addComponent(lblRol)
                    .addComponent(cboRol)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCip)
                    .addComponent(txtCip)
                    .addComponent(lblProyecto)
                    .addComponent(cboProyecto)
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

public frmGestionPersonal(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Gestión de Personal");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        for (int i = 0; i < gestion.getTotalProyectos(); i++)
            cboProyecto.addItem(gestion.getProyectos()[i].getCodigo());
        btnRegistrar.addActionListener(e -> guardar(false));
        btnActualizar.addActionListener(e -> guardar(true));
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        cboRol.addActionListener(e -> camposRol());
        tabla.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) navegar(); });
        listar();
        camposRol();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }


    private void camposRol() {
        boolean ingeniero = cboRol.getSelectedItem().toString().equals("Ingeniero Residente");
        txtCip.setEnabled(ingeniero);
        cboProyecto.setEnabled(ingeniero);
    }

    private Empleado crearEmpleado() {
        String dni = UtilGUI.texto(txtDni);
        String nombres = UtilGUI.texto(txtNombres);
        String apellidos = UtilGUI.texto(txtApellidos);
        String usuario = UtilGUI.texto(txtUsuario);
        String clave = new String(txtClave.getPassword());
        if (!dni.matches("[0-9]{8}")) throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        if (nombres.isEmpty() || apellidos.isEmpty() || usuario.isEmpty() || clave.isEmpty())
            throw new IllegalArgumentException("Complete todos los campos obligatorios.");
        String rol = cboRol.getSelectedItem().toString();
        if (rol.equals("Administrador")) return new Administrador(dni, nombres, apellidos, usuario, clave);
        if (rol.equals("Asesor Inmobiliario")) return new AsesorInmobiliario(dni, nombres, apellidos, usuario, clave);
        if (UtilGUI.texto(txtCip).isEmpty()) throw new IllegalArgumentException("Ingrese el CIP del ingeniero.");
        return new IngenieroResidente(dni, nombres, apellidos, usuario, clave,
                UtilGUI.texto(txtCip), cboProyecto.getSelectedItem().toString());
    }

    private void guardar(boolean actualizar) {
        try {
            Empleado empleado = crearEmpleado();
            boolean ok = actualizar ? gestion.actualizarEmpleado(empleado) : gestion.registrarEmpleado(empleado);
            if (ok) {
                JOptionPane.showMessageDialog(this, actualizar ? "Empleado actualizado." : "Empleado registrado.");
                listar(); limpiar();
            } else JOptionPane.showMessageDialog(this, "No se pudo guardar. Verifique DNI y usuario únicos, proyecto válido y que permanezca al menos un administrador.");
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void eliminar() {
        if (UtilGUI.texto(txtDni).isEmpty()) { JOptionPane.showMessageDialog(this,"Seleccione un registro para eliminar."); return; }
        if (!UtilGUI.confirmar(this, "¿Desea eliminar el registro " + UtilGUI.texto(txtDni) + "?")) return;

        if (gestion.eliminarEmpleado(UtilGUI.texto(txtDni))) {
            JOptionPane.showMessageDialog(this, "Empleado eliminado."); listar(); limpiar();
        } else JOptionPane.showMessageDialog(this, "No se pudo eliminar. Debe conservar un administrador y no eliminar empleados con ventas o avances registrados.");
    }

    private void listar() {
        modelo.setRowCount(0);
        for (int i = 0; i < gestion.getTotalEmpleados(); i++) {
            Empleado e = gestion.getEmpleados()[i];
            String cip = e instanceof IngenieroResidente ? ((IngenieroResidente)e).getCip() : "";
            String proyecto = e instanceof IngenieroResidente ? ((IngenieroResidente)e).getCodigoProyecto() : "";
            modelo.addRow(new Object[]{e.getDni(), e.getNombres(), e.getApellidos(),
                e.getUsuario(), e.getRol(), cip, proyecto});
        }
    }

    private void navegar() {
        int f = tabla.getSelectedRow();
        if (f < 0) return;
        txtDni.setText(modelo.getValueAt(f,0).toString());
        txtNombres.setText(modelo.getValueAt(f,1).toString());
        txtApellidos.setText(modelo.getValueAt(f,2).toString());
        txtUsuario.setText(modelo.getValueAt(f,3).toString());
        cboRol.setSelectedItem(modelo.getValueAt(f,4).toString());
        Empleado e = gestion.buscarEmpleado(txtDni.getText());
        txtClave.setText(e == null ? "" : e.getClave());
        if (e instanceof IngenieroResidente) {
            txtCip.setText(((IngenieroResidente)e).getCip());
            cboProyecto.setSelectedItem(((IngenieroResidente)e).getCodigoProyecto());
        } else txtCip.setText("");
        camposRol();
    }

    private void limpiar() {
        txtDni.setText(""); txtNombres.setText(""); txtApellidos.setText("");
        txtUsuario.setText(""); txtClave.setText(""); txtCip.setText("");
        cboRol.setSelectedIndex(0); txtDni.requestFocus();
    }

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
    private javax.swing.JLabel lblDni;
    private javax.swing.JTextField txtDni;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JLabel lblClave;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JLabel lblRol;
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JLabel lblCip;
    private javax.swing.JTextField txtCip;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JComboBox<String> cboProyecto;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
