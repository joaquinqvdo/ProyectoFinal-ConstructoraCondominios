package gui;

import clases.*;
import gestion.GestionSistema;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.*;

public class frmVistaUnidades extends JFrame {

    private GestionSistema gestion;

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        spTorres = new javax.swing.JScrollPane();
        pnlTorres = new javax.swing.JPanel();
        lblDisponible = new javax.swing.JLabel();
        lblSeparada = new javax.swing.JLabel();
        lblVendida = new javax.swing.JLabel();
        lblEntregada = new javax.swing.JLabel();
        lblProyecto.setText("Proyecto:");
        lblDisponible.setText("Disponible");
        lblSeparada.setText("Separada");
        lblVendida.setText("Vendida");
        lblEntregada.setText("Entregada");
        javax.swing.GroupLayout pnlTorresLayout = new javax.swing.GroupLayout(pnlTorres);
        pnlTorres.setLayout(pnlTorresLayout);
        pnlTorresLayout.setHorizontalGroup(pnlTorresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTorresLayout.createSequentialGroup().addGap(0, 900, Short.MAX_VALUE)));
        pnlTorresLayout.setVerticalGroup(pnlTorresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTorresLayout.createSequentialGroup().addGap(0, 420, Short.MAX_VALUE)));
        spTorres.setViewportView(pnlTorres);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblProyecto)
                .addGap(8)
                .addComponent(cboProyecto, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGroup(layout.createSequentialGroup()
                .addComponent(spTorres, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblDisponible)
                .addGap(12)
                .addComponent(lblSeparada)
                .addGap(12)
                .addComponent(lblVendida)
                .addGap(12)
                .addComponent(lblEntregada)
            )
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProyecto)
                    .addComponent(cboProyecto)
                )
                .addGap(10)
                .addComponent(spTorres, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE)
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDisponible)
                    .addComponent(lblSeparada)
                    .addComponent(lblVendida)
                    .addComponent(lblEntregada)
                )
            )
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmVistaUnidades(GestionSistema gestion) {
        initComponents();
        this.gestion = gestion;
        setTitle("Vista de Unidades por Torre y Piso");
        setSize(1150, 760);
        setLocationRelativeTo(null);
        pnlTorres.setLayout(new GridLayout(1, 0, 12, 12));
        pnlTorres.setBackground(Color.WHITE);
        lblDisponible.setOpaque(true);
        lblDisponible.setBackground(new Color(125, 205, 145));
        lblSeparada.setOpaque(true);
        lblSeparada.setBackground(new Color(255, 218, 105));
        lblVendida.setOpaque(true);
        lblVendida.setBackground(new Color(236, 130, 120));
        lblEntregada.setOpaque(true);
        lblEntregada.setBackground(new Color(125, 180, 235));
        for (int i = 0; i < gestion.getTotalProyectos(); i++)
            cboProyecto.addItem(gestion.getProyectos()[i].getCodigo() + " - " + gestion.getProyectos()[i].getNombre());
        cboProyecto.addActionListener(e -> dibujar());
        dibujar();
        utilitario.UtilGUI.alActivar(this, () -> recargarDatos());
    }

    private JLabel item(String texto,Color color){JLabel l=new JLabel("  "+texto+"  ");l.setOpaque(true);l.setBackground(color);return l;}
    private void dibujar(){
        gestion.actualizarEstados();
        pnlTorres.removeAll();if(cboProyecto.getSelectedItem()==null)return;
        String s=cboProyecto.getSelectedItem().toString();Proyecto p=gestion.buscarProyecto(s.substring(0,s.indexOf(" - ")));
        pnlTorres.setLayout(new GridLayout(1,p.getCantidadTorres(),12,12));
        for(int t=0;t<p.getCantidadTorres();t++){
            Torre torre=p.getTorres()[t];JPanel panel=new JPanel(new GridLayout(0,1,5,5));
            panel.setBorder(BorderFactory.createTitledBorder("Torre "+torre.getCodigo()+" | Avance "+String.format("%.1f",torre.calcularAvancePonderado())+"%"));
            for(int piso=p.getCantidadPisos();piso>=1;piso--){
                JPanel fila=new JPanel(new GridLayout(1,0,4,4));fila.setBorder(BorderFactory.createTitledBorder("Piso "+piso));
                boolean hay=false;
                for(int u=0;u<p.getTotalUnidades();u++){
                    UnidadInmobiliaria unidad=p.getUnidades()[u];
                    if(unidad.getTorre().equals(torre.getCodigo())&&unidad.getPiso()==piso){
                        hay=true;JButton b=new JButton(unidad.getCodigo()+"\n"+unidad.getEstado());
                        b.setOpaque(true);b.setBackground(colorEstado(unidad.getEstado()));b.setToolTipText(unidad.getTipo()+" | "+unidad.getAreaTechada()+" m² | S/ "+String.format("%.2f",unidad.calcularPrecio()));
                        b.addActionListener(e->JOptionPane.showMessageDialog(this,"Unidad: "+unidad.getCodigo()+"\nTipo: "+unidad.getTipo()+"\nEstado: "+unidad.getEstado()+"\nPrecio: S/ "+String.format("%.2f",unidad.calcularPrecio())));
                        fila.add(b);
                    }
                }
                if(!hay)fila.add(new JLabel("—"));
                panel.add(fila);
            }
            pnlTorres.add(panel);
        }
        pnlTorres.revalidate();pnlTorres.repaint();
    }
    private Color colorEstado(String estado){
        if(estado.equals("Disponible"))return new Color(125,205,145);
        if(estado.equals("Separada"))return new Color(255,218,105);
        if(estado.equals("Vendida"))return new Color(236,130,120);
        return new Color(125,180,235);
    }

    private void recargarDatos() {
        String anterior = (String)cboProyecto.getSelectedItem();
        cboProyecto.removeAllItems();
        for (int i = 0; i < gestion.getTotalProyectos(); i++) {
            clases.Proyecto proyecto = gestion.getProyectos()[i];
            cboProyecto.addItem(proyecto.getCodigo() + " - " + proyecto.getNombre());
        }
        utilitario.UtilGUI.restaurarSeleccion(cboProyecto, anterior);
        dibujar();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblProyecto, lblDisponible, lblSeparada, lblVendida, lblEntregada;
    private javax.swing.JComboBox<String> cboProyecto;
    private javax.swing.JScrollPane spTorres;
    private javax.swing.JPanel pnlTorres;
    // End of variables declaration//GEN-END:variables
}
