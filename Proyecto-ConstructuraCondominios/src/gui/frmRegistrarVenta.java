package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmRegistrarVenta extends JFrame {

    private GestionSistema gestion;
    private Usuario usuario;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblCliente = new javax.swing.JLabel();
        lblCliente.setText("Cliente (DNI - nombre):");
        cboCliente = new javax.swing.JComboBox<>();
        lblProyecto = new javax.swing.JLabel();
        lblProyecto.setText("Proyecto:");
        cboProyecto = new javax.swing.JComboBox<>();
        lblUnidad = new javax.swing.JLabel();
        lblUnidad.setText("Unidad disponible:");
        cboUnidad = new javax.swing.JComboBox<>();
        lblAdicionales = new javax.swing.JLabel();
        lblAdicionales.setText("Adicionales (AD001:1,AD002:1):");
        txtAdicionales = new javax.swing.JTextField();
        lblPaquete = new javax.swing.JLabel();
        lblPaquete.setText("Código de paquete (opcional):");
        txtPaquete = new javax.swing.JTextField();
        lblSeparacion = new javax.swing.JLabel();
        lblSeparacion.setText("Pago de separación (S/):");
        txtSeparacion = new javax.swing.JTextField();
        txtSeparacion.setText("1000");
        lblInicial = new javax.swing.JLabel();
        lblInicial.setText("Cuota inicial total (incluye separación):");
        txtInicial = new javax.swing.JTextField();
        lblCuotas = new javax.swing.JLabel();
        lblCuotas.setText("Número de cuotas directas (1 a 24):");
        txtCuotas = new javax.swing.JTextField();
        txtCuotas.setText("12");
        lblCopropietario = new javax.swing.JLabel();
        lblCopropietario.setText("DNI de copropietarios (separados por coma):");
        txtCopropietario = new javax.swing.JTextField();
        lblTipoComprobante = new javax.swing.JLabel();
        lblTipoComprobante.setText("Comprobante de separación:");
        cboTipoComprobante = new javax.swing.JComboBox<>();
        cboTipoComprobante.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Boleta", "Factura"}));
        lblRuc = new javax.swing.JLabel();
        lblRuc.setText("RUC (solo factura):");
        txtRuc = new javax.swing.JTextField();
        lblRazonSocial = new javax.swing.JLabel();
        lblRazonSocial.setText("Razón social (solo factura):");
        txtRazonSocial = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnRegistrar.setText("Registrar separación");
        btnLimpiar = new javax.swing.JButton();
        btnLimpiar.setText("Limpiar");
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Contrato", "Cliente", "Proyecto", "Unidad", "Tipo", "Total", "Estado", "Fecha separación"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblCliente)
                .addGap(8)
                .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblProyecto)
                .addGap(8)
                .addComponent(cboProyecto, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblUnidad)
                .addGap(8)
                .addComponent(cboUnidad, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblAdicionales)
                .addGap(8)
                .addComponent(txtAdicionales, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblPaquete)
                .addGap(8)
                .addComponent(txtPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblSeparacion)
                .addGap(8)
                .addComponent(txtSeparacion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblInicial)
                .addGap(8)
                .addComponent(txtInicial, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblCuotas)
                .addGap(8)
                .addComponent(txtCuotas, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblCopropietario)
                .addGap(8)
                .addComponent(txtCopropietario, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblTipoComprobante)
                .addGap(8)
                .addComponent(cboTipoComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblRuc)
                .addGap(8)
                .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblRazonSocial)
                .addGap(8)
                .addComponent(txtRazonSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnRegistrar)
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
                    .addComponent(lblCliente)
                    .addComponent(cboCliente)
                    .addComponent(lblProyecto)
                    .addComponent(cboProyecto)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUnidad)
                    .addComponent(cboUnidad)
                    .addComponent(lblAdicionales)
                    .addComponent(txtAdicionales)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPaquete)
                    .addComponent(txtPaquete)
                    .addComponent(lblSeparacion)
                    .addComponent(txtSeparacion)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblInicial)
                    .addComponent(txtInicial)
                    .addComponent(lblCuotas)
                    .addComponent(txtCuotas)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCopropietario)
                    .addComponent(txtCopropietario)
                    .addComponent(lblTipoComprobante)
                    .addComponent(cboTipoComprobante)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRuc)
                    .addComponent(txtRuc)
                    .addComponent(lblRazonSocial)
                    .addComponent(txtRazonSocial)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnLimpiar)
                )
                .addGap(10)
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmRegistrarVenta(GestionSistema gestion, Usuario usuario) {
        initComponents();
        this.gestion = gestion;
        this.usuario = usuario;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Separación y Venta de Unidades");
        setSize(1200, 760);
        setLocationRelativeTo(null);
        cargarCombos();
        btnRegistrar.addActionListener(e -> registrar());
        btnLimpiar.addActionListener(e -> limpiar());
        cboProyecto.addActionListener(e -> mostrarDisponibilidad());
        listar();
        mostrarDisponibilidad();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }


    private void cargarCombos(){
        for(int i=0;i<gestion.getTotalClientes();i++){Cliente c=gestion.getClientes()[i];cboCliente.addItem(c.getDni()+" - "+c.getNombreCompleto());}
        for(int i=0;i<gestion.getTotalProyectos();i++){Proyecto p=gestion.getProyectos()[i];cboProyecto.addItem(p.getCodigo()+" - "+p.getNombre());}
    }

    private String codigoProyecto(){
        String s=cboProyecto.getSelectedItem().toString();return s.substring(0,s.indexOf(" - "));
    }
    private String dniCliente(){
        String s=cboCliente.getSelectedItem().toString();return s.substring(0,s.indexOf(" - "));
    }

    private void registrar(){
        try{
            String adicionales=UtilGUI.texto(txtAdicionales);
            String[] codigos=new String[0];int[] cantidades=new int[0];
            if(!adicionales.isEmpty()){
                String[] items=adicionales.split(",");codigos=new String[items.length];cantidades=new int[items.length];
                for(int i=0;i<items.length;i++){String[] p=items[i].trim().split(":");if(p.length!=2)throw new Exception("Use el formato AD001:1,AD002:2.");codigos[i]=p[0].trim();cantidades[i]=Integer.parseInt(p[1].trim());}
            }
            int n=UtilGUI.entero(txtCuotas.getText());
            double separacion=UtilGUI.numero(txtSeparacion.getText());
            double inicial=UtilGUI.numero(txtInicial.getText());
            AsesorInmobiliario asesor=(AsesorInmobiliario)usuario;
            if(cboUnidad.getSelectedItem()==null)throw new Exception("Seleccione una unidad disponible.");
            String unidad=cboUnidad.getSelectedItem().toString().substring(0,cboUnidad.getSelectedItem().toString().indexOf(" - "));
            String mensaje=gestion.registrarVenta(dniCliente(),codigoProyecto(),unidad,
                    codigos,cantidades,UtilGUI.texto(txtPaquete),separacion,inicial,n,
                    UtilGUI.texto(txtCopropietario),asesor,cboTipoComprobante.getSelectedItem().toString(),
                    UtilGUI.texto(txtRuc),UtilGUI.texto(txtRazonSocial));
            JOptionPane.showMessageDialog(this,mensaje);
            if(mensaje.startsWith("Venta registrada")){listar();limpiar();mostrarDisponibilidad();}
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Verifique los datos: "+ex.getMessage());}
    }

    private void mostrarDisponibilidad(){
        if(cboProyecto.getSelectedItem()==null)return;
        Proyecto p=gestion.buscarProyecto(codigoProyecto());
        cboUnidad.removeAllItems();
        for(int i=0;i<p.getTotalUnidades();i++){
            UnidadInmobiliaria u=p.getUnidades()[i];
            if(u.getEstado().equals("Disponible")){
                cboUnidad.addItem(u.getCodigo()+" - Torre "+u.getTorre()+" - Piso "+u.getPiso()
                        +" - "+u.getTipo()+" - S/ "+String.format("%.2f",u.calcularPrecio()));
            }
        }
    }

    private void listar(){
        gestion.actualizarEstados();modelo.setRowCount(0);
        for(int i=0;i<gestion.getTotalVentas();i++){Venta v=gestion.getVentas()[i];modelo.addRow(new Object[]{v.getNumeroContrato(),v.getCliente().getNombreCompleto(),v.getProyecto().getCodigo(),v.getUnidad().getCodigo(),v.getUnidad().getTipo(),String.format("%.2f",v.calcularTotalVenta()),v.getEstado(),UtilGUI.fecha(v.getFechaSeparacion())});}
    }
    private void limpiar(){txtAdicionales.setText("");txtPaquete.setText("");txtSeparacion.setText("1000");txtInicial.setText("");txtCuotas.setText("12");txtCopropietario.setText("");cboTipoComprobante.setSelectedIndex(0);txtRuc.setText("");txtRazonSocial.setText("");}

    private void recargarDatos() {
        gestion.actualizarEstados();
        String cliente = (String)cboCliente.getSelectedItem();
        String proyecto = (String)cboProyecto.getSelectedItem();
        String unidad = (String)cboUnidad.getSelectedItem();
        cboCliente.removeAllItems(); cboProyecto.removeAllItems();
        cargarCombos();
        UtilGUI.restaurarSeleccion(cboCliente, cliente);
        UtilGUI.restaurarSeleccion(cboProyecto, proyecto);
        listar(); mostrarDisponibilidad();
        UtilGUI.restaurarSeleccion(cboUnidad, unidad);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblCliente;
    private javax.swing.JComboBox<String> cboCliente;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JComboBox<String> cboProyecto;
    private javax.swing.JLabel lblUnidad;
    private javax.swing.JComboBox<String> cboUnidad;
    private javax.swing.JLabel lblAdicionales;
    private javax.swing.JTextField txtAdicionales;
    private javax.swing.JLabel lblPaquete;
    private javax.swing.JTextField txtPaquete;
    private javax.swing.JLabel lblSeparacion;
    private javax.swing.JTextField txtSeparacion;
    private javax.swing.JLabel lblInicial;
    private javax.swing.JTextField txtInicial;
    private javax.swing.JLabel lblCuotas;
    private javax.swing.JTextField txtCuotas;
    private javax.swing.JLabel lblCopropietario;
    private javax.swing.JTextField txtCopropietario;
    private javax.swing.JLabel lblTipoComprobante;
    private javax.swing.JComboBox<String> cboTipoComprobante;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JTextField txtRuc;
    private javax.swing.JLabel lblRazonSocial;
    private javax.swing.JTextField txtRazonSocial;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
