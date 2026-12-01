package gui;

import clases.Usuario;
import gestion.GestionSistema;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import utilitario.EscritorioPersonalizado;

public class frmPrincipal extends JFrame {

    private GestionSistema gestion;
    private Usuario usuario;
    private javax.swing.JFrame[] ventanas = new javax.swing.JFrame[100];

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        escritorio = new utilitario.EscritorioPersonalizado();
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(escritorio, javax.swing.GroupLayout.DEFAULT_SIZE, 1180, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(escritorio, javax.swing.GroupLayout.DEFAULT_SIZE, 720, Short.MAX_VALUE))
        );
        pack();
    } // </editor-fold>//GEN-END:initComponents

public frmPrincipal(GestionSistema gestion, Usuario usuario) {
        initComponents();
        this.gestion = gestion;
        this.usuario = usuario;
        setTitle("Sistema de Gestión - Constructora e Inmobiliaria | " + usuario.getRol());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 760);
        setLocationRelativeTo(null);
        crearMenu();
    }


    private JMenuItem item(String texto, String icono, Runnable accion) {
        JMenuItem item = new JMenuItem(texto);
        if (icono != null) {
            item.setIcon(utilitario.UtilGUI.cargarIcono("/imagenes/" + icono));
        }
        item.addActionListener(e -> accion.run());
        return item;
    }

    private void abrir(javax.swing.JFrame ventana) {
        for (int i = 0; i < ventanas.length; i++) {
            if (ventanas[i] != null && ventanas[i].isDisplayable()
                    && ventanas[i].getClass() == ventana.getClass()) {
                ventana.dispose();
                ventanas[i].toFront();
                ventanas[i].requestFocus();
                return;
            }
        }
        for (int i = 0; i < ventanas.length; i++) {
            if (ventanas[i] == null || !ventanas[i].isDisplayable()) {
                ventanas[i] = ventana;
                ventana.setLocationRelativeTo(this);
                ventana.setVisible(true);
                return;
            }
        }
        ventana.dispose();
        JOptionPane.showMessageDialog(this, "Cierre alguna ventana antes de abrir otra.");
    }

    private void cerrarVentanas() {
        for (int i = 0; i < ventanas.length; i++) {
            if (ventanas[i] != null) ventanas[i].dispose();
            ventanas[i] = null;
        }
    }

    private void crearMenu() {
        JMenuBar barra = new JMenuBar();
        JMenu mnMantenimiento = new JMenu("Mantenimiento");
        JMenu mnOperaciones = new JMenu("Operaciones");
        JMenu mnObra = new JMenu("Obra y Entrega");
        JMenu mnConsultas = new JMenu("Consultas y Reportes");
        JMenu mnSalir = new JMenu("Salir");

        boolean admin = usuario.getRol().equals("Administrador");
        boolean asesor = usuario.getRol().equals("Asesor Inmobiliario");
        boolean ingeniero = usuario.getRol().equals("Ingeniero Residente");

        if (admin) {
            mnMantenimiento.add(item("Gestión de Personal", "mantenimiento.png",
                    () -> abrir(new frmGestionPersonal(gestion))));
            mnMantenimiento.add(item("Gestión de Proyectos", "archivo.png",
                    () -> abrir(new frmGestionProyectos(gestion))));
            mnMantenimiento.add(item("Gestión de Unidades", "book.png",
                    () -> abrir(new frmGestionUnidades(gestion))));
            mnMantenimiento.add(item("Gestión de Adicionales", "edit.png",
                    () -> abrir(new frmGestionAdicionales(gestion))));
            mnMantenimiento.add(item("Gestión de Paquetes", "archivo.png",
                    () -> abrir(new frmGestionPaquetes(gestion))));
        }
        if (asesor) {
            mnMantenimiento.add(item("Gestión de Clientes", "mantenimiento.png",
                    () -> abrir(new frmGestionClientes(gestion))));
        }

        if (asesor) {
            mnOperaciones.add(item("Registrar Separación / Venta", "archivo.png",
                    () -> abrir(new frmRegistrarVenta(gestion, usuario))));
            mnOperaciones.add(item("Pagos y Estado de Cuenta", "consultar.png",
                    () -> abrir(new frmGestionPagos(gestion))));
        }

        if (ingeniero) {
            mnObra.add(item("Registrar Avance de Obra", "edit.png",
                    () -> abrir(new frmAvanceObra(gestion, usuario))));
            mnObra.add(item("Entrega y Postventa", "archivo.png",
                    () -> abrir(new frmEntregaPostventa(gestion, usuario))));
        }

        if (admin) {
            mnConsultas.add(item("Reportes Gerenciales", "reporte.png",
                    () -> abrir(new frmReportes(gestion))));
        }
        if (admin || asesor) {
            mnConsultas.add(item("Vista de Unidades por Torre", "consultar.png",
                    () -> abrir(new frmVistaUnidades(gestion))));
        }

        mnSalir.add(item("Cerrar sesión", "cerrar.png", () -> {
            int r = JOptionPane.showConfirmDialog(this, "¿Desea cerrar la sesión?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                cerrarVentanas();
                new frmLogin(gestion).setVisible(true);
                dispose();
            }
        }));
        mnSalir.add(item("Salir del sistema", "cerrar.png", () -> System.exit(0)));

        if (mnMantenimiento.getItemCount() > 0) barra.add(mnMantenimiento);
        if (mnOperaciones.getItemCount() > 0) barra.add(mnOperaciones);
        if (mnObra.getItemCount() > 0) barra.add(mnObra);
        if (mnConsultas.getItemCount() > 0) barra.add(mnConsultas);
        barra.add(mnSalir);
        setJMenuBar(barra);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private utilitario.EscritorioPersonalizado escritorio;
    // End of variables declaration//GEN-END:variables
}
