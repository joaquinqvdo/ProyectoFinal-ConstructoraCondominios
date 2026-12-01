package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmGestionPagos extends JFrame {

    private GestionSistema gestion;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblVenta = new javax.swing.JLabel();
        lblVenta.setText("Venta:");
        cboVenta = new javax.swing.JComboBox<>();
        lblCuota = new javax.swing.JLabel();
        lblCuota.setText("Cuota:");
        cboCuota = new javax.swing.JComboBox<>();
        lblTipo = new javax.swing.JLabel();
        lblTipo.setText("Comprobante:");
        cboTipo = new javax.swing.JComboBox<>();
        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Boleta", "Factura"}));
        lblRuc = new javax.swing.JLabel();
        lblRuc.setText("RUC (solo factura):");
        txtRuc = new javax.swing.JTextField();
        lblRazon = new javax.swing.JLabel();
        lblRazon.setText("Razón social (solo factura):");
        txtRazon = new javax.swing.JTextField();
        lblDesembolso = new javax.swing.JLabel();
        lblDesembolso.setText("Desembolso bancario (S/):");
        txtDesembolso = new javax.swing.JTextField();
        btnFirmar = new javax.swing.JButton();
        btnFirmar.setText("Firmar contrato / pagar inicial");
        btnPagar = new javax.swing.JButton();
        btnPagar.setText("Registrar pago de cuota");
        btnBanco = new javax.swing.JButton();
        btnBanco.setText("Registrar desembolso bancario");
        btnEstado = new javax.swing.JButton();
        btnEstado.setText("Actualizar estado de cuenta");
        btnComprobantes = new javax.swing.JButton();
        btnComprobantes.setText("Ver comprobantes");
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"N°", "Vencimiento", "Monto", "Interés mora", "Estado"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        spEstado = new javax.swing.JScrollPane();
        txtEstado = new javax.swing.JTextArea(6, 35);
        txtEstado.setEditable(false);
        spEstado.setViewportView(txtEstado);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblVenta)
                .addGap(8)
                .addComponent(cboVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblCuota)
                .addGap(8)
                .addComponent(cboCuota, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblTipo)
                .addGap(8)
                .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblRuc)
                .addGap(8)
                .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblRazon)
                .addGap(8)
                .addComponent(txtRazon, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblDesembolso)
                .addGap(8)
                .addComponent(txtDesembolso, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnFirmar)
                .addGap(12)
                .addComponent(btnPagar)
                .addGap(12)
                .addComponent(btnBanco)
                .addGap(12)
                .addComponent(btnEstado)
                .addGap(12)
                .addComponent(btnComprobantes)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(spEstado, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVenta)
                    .addComponent(cboVenta)
                    .addComponent(lblCuota)
                    .addComponent(cboCuota)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(cboTipo)
                    .addComponent(lblRuc)
                    .addComponent(txtRuc)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRazon)
                    .addComponent(txtRazon)
                    .addComponent(lblDesembolso)
                    .addComponent(txtDesembolso)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnFirmar)
                    .addComponent(btnPagar)
                    .addComponent(btnBanco)
                    .addComponent(btnEstado)
                    .addComponent(btnComprobantes)
                )
                .addGap(10)
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                .addGap(10)
                .addComponent(spEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmGestionPagos(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Pagos, Comprobantes y Estado de Cuenta");
        setSize(1200, 820);
        setLocationRelativeTo(null);
        txtEstado.setEditable(false);
        cargarVentas();
        cboVenta.addActionListener(e -> listarCuotas());
        btnFirmar.addActionListener(e -> firmar());
        btnPagar.addActionListener(e -> pagar());
        btnBanco.addActionListener(e -> banco());
        btnEstado.addActionListener(e -> mostrarEstado());
        btnComprobantes.addActionListener(e -> verComprobantes());
        listarCuotas();
        mostrarEstado();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }


    private void cargarVentas(){
        for(int i=0;i<gestion.getTotalVentas();i++){Venta v=gestion.getVentas()[i];cboVenta.addItem(v.getNumeroContrato()+" - "+v.getCliente().getNombreCompleto());}
    }
    private Venta ventaSeleccionada(){
        if(cboVenta.getSelectedItem()==null)return null;
        String s=cboVenta.getSelectedItem().toString();return gestion.buscarVenta(s.substring(0,s.indexOf(" - ")));
    }
    private String numeroContrato(){Venta v=ventaSeleccionada();return v==null?"":v.getNumeroContrato();}
    private String ruc(){return UtilGUI.texto(txtRuc);}
    private String razon(){return UtilGUI.texto(txtRazon);}
    private String tipo(){return cboTipo.getSelectedItem().toString();}

    private void firmar(){
        Venta v=ventaSeleccionada();if(v==null)return;
        String error=gestion.validarDatosFactura(tipo(),ruc(),razon());
        if(!error.isEmpty()){JOptionPane.showMessageDialog(this,error);return;}
        double pendiente=v.getCuotaInicial()-v.getMontoSeparacion();
        if(gestion.firmarContrato(v.getNumeroContrato(),tipo(),ruc(),razon())){
            JOptionPane.showMessageDialog(this,"Contrato firmado. Pago de cuota inicial registrado: S/ "+String.format("%.2f",pendiente));
            listarCuotas();mostrarEstado();
        }else JOptionPane.showMessageDialog(this,"No se pudo firmar. Verifique que la venta esté separada.");
    }
    private void pagar(){
        Venta v=ventaSeleccionada();if(v==null||cboCuota.getSelectedItem()==null)return;
        String error=gestion.validarDatosFactura(tipo(),ruc(),razon());if(!error.isEmpty()){JOptionPane.showMessageDialog(this,error);return;}
        try{
            int numero=Integer.parseInt(cboCuota.getSelectedItem().toString().split(" - ")[0]);
            if(gestion.registrarPagoCuota(v.getNumeroContrato(),numero,tipo(),ruc(),razon())){
                JOptionPane.showMessageDialog(this,"Pago registrado y comprobante generado.");listarCuotas();mostrarEstado();
            }else JOptionPane.showMessageDialog(this,"No se pudo registrar el pago. Revise estado de venta y cuota.");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}
    }
    private void banco(){
        Venta v=ventaSeleccionada();if(v==null)return;
        String error=gestion.validarDatosFactura(tipo(),ruc(),razon());if(!error.isEmpty()){JOptionPane.showMessageDialog(this,error);return;}
        try{
            double monto=UtilGUI.numero(txtDesembolso.getText());
            if(gestion.registrarDesembolsoBanco(v.getNumeroContrato(),monto,tipo(),ruc(),razon())){
                JOptionPane.showMessageDialog(this,"Desembolso bancario registrado.");mostrarEstado();listarCuotas();
            }else JOptionPane.showMessageDialog(this,"No se pudo registrar el desembolso. Verifique modalidad y saldo.");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Ingrese un monto válido.");}
    }

    private void listarCuotas(){
        modelo.setRowCount(0);cboCuota.removeAllItems();Venta v=ventaSeleccionada();if(v==null)return;
        gestion.actualizarEstados();
        for(int i=0;i<v.getNumeroCuotas();i++){Cuota c=v.getCronograma()[i];if(c==null)continue;
            modelo.addRow(new Object[]{c.getNumero(),UtilGUI.fecha(c.getFechaVencimiento()),String.format("%.2f",c.getMonto()),
                String.format("%.2f",c.calcularInteresMoraPendiente(new java.util.Date(),GestionSistema.INTERES_MORA_MENSUAL)),c.isPagada()?"Pagada":(c.getFechaVencimiento().before(new java.util.Date())?"Vencida":"Pendiente")});
            if(!c.isPagada())cboCuota.addItem(c.getNumero()+" - S/ "+String.format("%.2f",c.getMonto()));
        }
        mostrarEstado();
    }
    private void mostrarEstado(){
        Venta v=ventaSeleccionada();if(v==null){txtEstado.setText("No hay ventas registradas.");return;}
        gestion.actualizarEstados();
        txtEstado.setText("ESTADO DE CUENTA\nContrato: "+v.getNumeroContrato()+"\nCliente: "+v.getCliente().getNombreCompleto()
                +"\nProyecto / Unidad: "+v.getProyecto().getNombre()+" / "+v.getUnidad().getCodigo()
                +"\nPrecio de unidad: S/ "+String.format("%.2f",v.calcularPrecioUnidad())
                +"\nAdicionales: S/ "+String.format("%.2f",v.calcularPrecioAdicionales())
                +"\nPaquete: S/ "+String.format("%.2f",v.getPrecioPaqueteContratado())
                +"\nBeneficio: S/ "+String.format("%.2f",v.calcularBeneficio())
                +"\nIGV construcción: S/ "+String.format("%.2f",v.calcularIGV())
                +"\nPrecio total: S/ "+String.format("%.2f",v.calcularTotalVenta())
                +"\nTotal pagado (incluye intereses): S/ "+String.format("%.2f",v.calcularTotalPagado())
                +"\nCapital pagado: S/ "+String.format("%.2f",v.calcularCapitalPagado())
                +"\nIntereses pagados: S/ "+String.format("%.2f",v.calcularInteresesPagados())
                +"\nIntereses pendientes: S/ "+String.format("%.2f",v.calcularInteresesPendientes(new java.util.Date()))
                +"\nSaldo pendiente: S/ "+String.format("%.2f",v.calcularSaldoPendiente())
                +"\nMonto vencido con interés: S/ "+String.format("%.2f",v.calcularMontoVencido(new java.util.Date()))
                +"\nCuotas vencidas: "+v.contarCuotasVencidas(new java.util.Date())
                +"\nEstado: "+v.getEstado()+"\nHistorial: "+historial(v));
    }
    private String historial(Venta v){
        String texto="";
        for(int i=0;i<v.getTotalEstados();i++){
            if(i>0)texto+=" -> ";
            texto+=v.getHistorialEstados()[i]+" ("+UtilGUI.fecha(v.getFechasEstados()[i])+")";
        }
        return texto;
    }

    private void verComprobantes(){
        Venta v=ventaSeleccionada();if(v==null)return;
        DefaultTableModel m=UtilGUI.crearModelo("Número","Tipo","Fecha","Concepto","Monto","IGV","Interés","RUC","Razón social");
        for(int i=0;i<gestion.getTotalComprobantes();i++){
            Comprobante c=gestion.getComprobantes()[i];
            if(c.getVenta()==v){
                m.addRow(new Object[]{c.getNumero(),c.getTipo(),UtilGUI.fecha(c.getFecha()),c.getConcepto(),
                    String.format("%.2f",c.getMonto()),String.format("%.2f",c.getIgv()),
                    String.format("%.2f",c.getInteres()),c.getRuc(),c.getRazonSocial()});
            }
        }
        JTable t=new JTable(m);
        JOptionPane.showMessageDialog(this,new JScrollPane(t),
                "Comprobantes de "+v.getNumeroContrato(),JOptionPane.INFORMATION_MESSAGE);
    }

    private void recargarDatos() {
        gestion.actualizarEstados();
        String anterior = (String)cboVenta.getSelectedItem();
        cboVenta.removeAllItems(); cargarVentas();
        UtilGUI.restaurarSeleccion(cboVenta, anterior);
        listarCuotas(); mostrarEstado();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblVenta;
    private javax.swing.JComboBox<String> cboVenta;
    private javax.swing.JLabel lblCuota;
    private javax.swing.JComboBox<String> cboCuota;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JTextField txtRuc;
    private javax.swing.JLabel lblRazon;
    private javax.swing.JTextField txtRazon;
    private javax.swing.JLabel lblDesembolso;
    private javax.swing.JTextField txtDesembolso;
    private javax.swing.JButton btnFirmar;
    private javax.swing.JButton btnPagar;
    private javax.swing.JButton btnBanco;
    private javax.swing.JButton btnEstado;
    private javax.swing.JButton btnComprobantes;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JScrollPane spEstado;
    private javax.swing.JTextArea txtEstado;
    // End of variables declaration//GEN-END:variables
}
