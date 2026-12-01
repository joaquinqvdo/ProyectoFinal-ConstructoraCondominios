package utilitario;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JDesktopPane;

public class EscritorioPersonalizado extends JDesktopPane {
    private BufferedImage img;

    public EscritorioPersonalizado() {
        try {
            java.net.URL recurso = getClass().getResource("/imagenes/fondoCondominios.jpg");
            if (recurso != null) {
                img = ImageIO.read(recurso);
            } else {
                File archivo = new File("src/imagenes/fondoCondominios.jpg");
                if (archivo.isFile()) {
                    img = ImageIO.read(archivo);
                } else {
                    System.err.println("No se encontró /imagenes/fondoCondominios.jpg");
                }
            }
        } catch (Exception e) {
            System.err.println("No se pudo cargar el fondo del escritorio: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (img != null) {
            g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
