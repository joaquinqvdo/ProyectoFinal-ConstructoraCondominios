package utilitario;

import java.awt.GridLayout;
import java.io.File;
import java.net.URL;
import javax.swing.ImageIcon;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class UtilGUI {

    /**
     * Carga un icono desde los recursos del proyecto. Si NetBeans ejecuta el
     * proyecto desde una carpeta donde los recursos aún no están en el
     * classpath, intenta también la ruta src/ para evitar NullPointerException.
     */
    public static ImageIcon cargarIcono(String ruta) {
        URL recurso = UtilGUI.class.getResource(ruta.startsWith("/") ? ruta : "/" + ruta);
        if (recurso != null) {
            return new ImageIcon(recurso);
        }

        String nombre = ruta.startsWith("/") ? ruta.substring(1) : ruta;
        File[] posibles = {
            new File("src", nombre),
            new File(nombre),
            new File("../src", nombre)
        };
        for (File archivo : posibles) {
            if (archivo.isFile()) {
                return new ImageIcon(archivo.getAbsolutePath());
            }
        }

        // Devuelve un icono vacío en vez de provocar un NullPointerException.
        System.err.println("No se encontró el recurso gráfico: " + ruta);
        return new ImageIcon();
    }
    public static JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 7));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    public static void agregarCampo(JPanel panel, String etiqueta, JComponent campo) {
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    public static DefaultTableModel crearModelo(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    public static String texto(JTextField campo) {
        return campo.getText().trim();
    }

    public static double numero(String valor) {
        double numero = Double.parseDouble(valor.trim());
        if (!Double.isFinite(numero)) throw new IllegalArgumentException("Ingrese un número finito válido.");
        return numero;
    }

    public static Date fechaEntrada(String valor) {
        if (valor == null || !valor.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}"))
            throw new IllegalArgumentException("Use una fecha válida con formato AAAA-MM-DD.");
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        formato.setLenient(false);
        try { return formato.parse(valor); }
        catch (java.text.ParseException ex) {
            throw new IllegalArgumentException("La fecha no existe en el calendario.");
        }
    }

    public static boolean confirmar(java.awt.Component ventana, String mensaje) {
        return javax.swing.JOptionPane.showConfirmDialog(ventana, mensaje, "Confirmar eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.WARNING_MESSAGE)
                == javax.swing.JOptionPane.YES_OPTION;
    }

    public static void restaurarSeleccion(javax.swing.JComboBox<String> combo, String anterior) {
        if (anterior != null) {
            for (int i = 0; i < combo.getItemCount(); i++) {
                String item = combo.getItemAt(i);
                if (item.equals(anterior) || (anterior.contains(" - ") && item.contains(" - ")
                        && item.substring(0, item.indexOf(" - ")).equals(anterior.substring(0, anterior.indexOf(" - "))))) {
                    combo.setSelectedIndex(i);
                    return;
                }
            }
        }
        if (combo.getItemCount() > 0) combo.setSelectedIndex(0);
    }

    public static void alActivar(javax.swing.JFrame ventana, Runnable accion) {
        ventana.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowActivated(java.awt.event.WindowEvent evento) { accion.run(); }
        });
    }

    public static int entero(String valor) {
        return Integer.parseInt(valor.trim());
    }

    public static String fecha(Date fecha) {
        if (fecha == null) return "";
        return new SimpleDateFormat("dd/MM/yyyy").format(fecha);
    }
}
