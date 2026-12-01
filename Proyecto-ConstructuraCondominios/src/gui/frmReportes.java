package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.UtilGUI;

public class frmReportes extends JFrame {

    private GestionSistema gestion;
    private DefaultTableModel modelo;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblReporte = new javax.swing.JLabel();
        lblReporte.setText("Tipo de reporte:");
        cboReporte = new javax.swing.JComboBox<>();
        cboReporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Inventario por proyecto y torre", "Productividad del personal", "Cartera morosa", "Ingresos por rango de fechas"}));
        lblDesde = new javax.swing.JLabel();
        lblDesde.setText("Desde (AAAA-MM-DD):");
        txtDesde = new javax.swing.JTextField();
        txtDesde.setText("2026-01-01");
        lblHasta = new javax.swing.JLabel();
        lblHasta.setText("Hasta (AAAA-MM-DD):");
        txtHasta = new javax.swing.JTextField();
        txtHasta.setText("2027-12-31");
        btnGenerar = new javax.swing.JButton();
        btnGenerar.setText("Generar reporte");
        spTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        tabla.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Reporte"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) { return false; }
        });
        tabla.setRowHeight(22);
        spTabla.setViewportView(tabla);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblReporte)
                .addGap(8)
                .addComponent(cboReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(lblDesde)
                .addGap(8)
                .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblHasta)
                .addGap(8)
                .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnGenerar)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReporte)
                    .addComponent(cboReporte)
                    .addComponent(lblDesde)
                    .addComponent(txtDesde)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHasta)
                    .addComponent(txtHasta)
                )
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGenerar)
                )
                .addGap(10)
                .addComponent(spTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmReportes(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        modelo = (DefaultTableModel) tabla.getModel();
        setTitle("Reportes Gerenciales");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        btnGenerar.addActionListener(e -> generar());
        cboReporte.addActionListener(e -> generar());
        generar();
        utilitario.UtilGUI.alActivar(this, () -> refrescarReportes());
    }


    private void refrescarReportes() {
        if (cboReporte.getSelectedIndex() == 3) {
            try {
                Date desde = UtilGUI.fechaEntrada(UtilGUI.texto(txtDesde));
                Date hasta = UtilGUI.fechaEntrada(UtilGUI.texto(txtHasta));
                if (hasta.before(desde)) return;
            } catch (IllegalArgumentException ex) { return; }
        }
        generar();
    }

    private void preparar(String... columnas){
        modelo=UtilGUI.crearModelo(columnas);tabla.setModel(modelo);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for(int i=0;i<columnas.length;i++) tabla.getColumnModel().getColumn(i).setPreferredWidth(i==1?210:150);
    }
    private void generar(){
        gestion.actualizarEstados();
        String tipo=cboReporte.getSelectedItem().toString();
        if(tipo.startsWith("Inventario"))inventario();
        else if(tipo.startsWith("Productividad"))productividad();
        else if(tipo.startsWith("Cartera"))morosos();
        else ingresos();
    }
    private void inventario(){
        preparar("Proyecto","Torre","Total unidades","Disponibles","Separadas","Vendidas","Entregadas","% vendido");
        int granTotal=0,granDisp=0,granSep=0,granVen=0,granEnt=0;
        for(int p=0;p<gestion.getTotalProyectos();p++){
            Proyecto proyecto=gestion.getProyectos()[p];
            for(int t=0;t<proyecto.getCantidadTorres();t++){
                String torre=proyecto.getTorres()[t].getCodigo();int total=0,disp=0,sep=0,ven=0,ent=0;
                for(int u=0;u<proyecto.getTotalUnidades();u++){
                    UnidadInmobiliaria unidad=proyecto.getUnidades()[u];
                    if(unidad.getTorre().equals(torre)){
                        total++;
                        if(unidad.getEstado().equals("Disponible"))disp++;
                        else if(unidad.getEstado().equals("Separada"))sep++;
                        else if(unidad.getEstado().equals("Vendida"))ven++;
                        else if(unidad.getEstado().equals("Entregada"))ent++;
                    }
                }
                double porcentaje=total==0?0:(ven+ent)*100.0/total;
                modelo.addRow(new Object[]{proyecto.getCodigo()+" - "+proyecto.getNombre(),torre,total,disp,sep,ven,ent,String.format("%.2f%%",porcentaje)});
                granTotal+=total;granDisp+=disp;granSep+=sep;granVen+=ven;granEnt+=ent;
            }
        }
        double porcentajeTotal=granTotal==0?0:(granVen+granEnt)*100.0/granTotal;
        modelo.addRow(new Object[]{"TOTAL GENERAL","",granTotal,granDisp,granSep,granVen,granEnt,String.format("%.2f%%",porcentajeTotal)});
    }
    private void productividad(){
        preparar("Tipo", "Empleado", "Proyecto", "Ventas cerradas", "Monto vendido", "Registros de avance", "Avance aportado (p.p.)");
        gestion.GestionReportes reportes = new gestion.GestionReportes(gestion);
        int totalVentas = 0, totalRegistros = 0;
        double totalMonto = 0;
        for (int i = 0; i < gestion.getTotalEmpleados(); i++) {
            Empleado empleado = gestion.getEmpleados()[i];
            if (empleado instanceof AsesorInmobiliario) {
                for (int p = 0; p < gestion.getTotalProyectos(); p++) {
                    Proyecto proyecto = gestion.getProyectos()[p];
                    int cantidad = 0; double monto = 0;
                    for (int j = 0; j < gestion.getTotalVentas(); j++) {
                        Venta venta = gestion.getVentas()[j];
                        if (venta.getAsesor().getDni().equals(empleado.getDni())
                                && venta.getProyecto() == proyecto
                                && !venta.getEstado().equals("Separada") && !venta.getEstado().equals("Desistida")) {
                            cantidad++; monto += venta.calcularTotalVenta();
                        }
                    }
                    modelo.addRow(new Object[]{"Asesor",empleado.getNombreCompleto(),proyecto.getCodigo(),cantidad,
                        String.format("S/ %.2f",monto),"-","-"});
                    totalVentas += cantidad; totalMonto += monto;
                }
            } else if (empleado instanceof IngenieroResidente) {
                IngenieroResidente ingeniero = (IngenieroResidente) empleado;
                for (int p = 0; p < gestion.getTotalProyectos(); p++) {
                    Proyecto proyecto = gestion.getProyectos()[p];
                    double[] productividad = reportes.productividadIngeniero(empleado.getDni(),proyecto.getCodigo());
                    if (productividad[0] > 0 || ingeniero.getCodigoProyecto().equalsIgnoreCase(proyecto.getCodigo())) {
                        modelo.addRow(new Object[]{"Ingeniero",empleado.getNombreCompleto(),proyecto.getCodigo(),"-","-",
                            (int)productividad[0],String.format("%.2f",productividad[1])});
                        totalRegistros += (int)productividad[0];
                    }
                }
            }
        }
        modelo.addRow(new Object[]{"TOTAL GENERAL","","",totalVentas,String.format("S/ %.2f",totalMonto),totalRegistros,"-"});
    }
    private void morosos(){
        preparar("Contrato","Cliente","Proyecto","Unidad","Cuotas vencidas","Monto adeudado","Días de atraso");
        Date hoy=new Date();int contratos=0,totalCuotas=0;double totalAdeudado=0;
        for(int i=0;i<gestion.getTotalVentas();i++){
            Venta v=gestion.getVentas()[i];int vencidas=v.contarCuotasVencidas(hoy);
            if(vencidas>0){
                long maxDias=0;
                for(int c=0;c<v.getNumeroCuotas();c++){
                    Cuota q=v.getCronograma()[c];
                    if(q!=null&&!q.isPagada()&&q.getFechaVencimiento().before(hoy)){
                        long dias=(hoy.getTime()-q.getFechaVencimiento().getTime())/(1000L*60*60*24);
                        if(dias>maxDias)maxDias=dias;
                    }
                }
                double monto=v.calcularMontoVencido(hoy);
                modelo.addRow(new Object[]{v.getNumeroContrato(),v.getCliente().getNombreCompleto(),v.getProyecto().getNombre(),
                    v.getUnidad().getCodigo(),vencidas,String.format("S/ %.2f",monto),maxDias});
                contratos++;totalCuotas+=vencidas;totalAdeudado+=monto;
            }
        }
        modelo.addRow(new Object[]{"TOTAL GENERAL",contratos+" contratos","","",totalCuotas,
                String.format("S/ %.2f",totalAdeudado),""});
    }
    private void ingresos(){
        try {
            Date desde = UtilGUI.fechaEntrada(UtilGUI.texto(txtDesde));
            Date hasta = UtilGUI.fechaEntrada(UtilGUI.texto(txtHasta));
            if (hasta.before(desde)) throw new IllegalArgumentException("La fecha final no puede ser anterior a la inicial.");
            java.util.Calendar calendario = java.util.Calendar.getInstance();
            calendario.setTime(hasta); calendario.add(java.util.Calendar.DAY_OF_MONTH,1);
            hasta = calendario.getTime();
            preparar("Fecha", "Proyecto", "Unidad", "Concepto", "Cobro unidad neta", "Cobro adicionales",
                    "Cobro paquete", "IGV cobrado", "Intereses", "Total cobrado");
            gestion.GestionReportes reportes = new gestion.GestionReportes(gestion);
            for (int p = 0; p < gestion.getTotalProyectos(); p++) {
                Proyecto proyecto = gestion.getProyectos()[p];
                for (int i = 0; i < gestion.getTotalComprobantes(); i++) {
                    Comprobante comprobante = gestion.getComprobantes()[i];
                    if (comprobante.getVenta().getProyecto() == proyecto
                            && !comprobante.getFecha().before(desde) && comprobante.getFecha().before(hasta)) {
                        DetalleIngreso detalle = new DetalleIngreso(comprobante);
                        modelo.addRow(new Object[]{UtilGUI.fecha(comprobante.getFecha()),proyecto.getNombre(),
                            comprobante.getVenta().getUnidad().getCodigo(),comprobante.getConcepto(),
                            importe(detalle.getUnidad()),importe(detalle.getAdicionales()),importe(detalle.getPaquete()),
                            importe(detalle.getIgv()),importe(detalle.getInteres()),importe(comprobante.getMonto())});
                    }
                }
                agregarTotalIngresos("SUBTOTAL " + proyecto.getCodigo(),reportes.calcularIngresos(proyecto.getCodigo(),desde,hasta));
            }
            agregarTotalIngresos("TOTAL GENERAL",reportes.calcularIngresos(null,desde,hasta));
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Revise el rango de fechas: " + ex.getMessage()); }
    }
    private String importe(double monto) { return String.format("S/ %.2f",monto); }
    private void agregarTotalIngresos(String nombre, double[] valores) {
        modelo.addRow(new Object[]{"",nombre,"","",importe(valores[0]),importe(valores[1]),importe(valores[2]),
            importe(valores[3]),importe(valores[4]),importe(valores[5])});
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblReporte;
    private javax.swing.JComboBox<String> cboReporte;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JTextField txtHasta;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JScrollPane spTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
