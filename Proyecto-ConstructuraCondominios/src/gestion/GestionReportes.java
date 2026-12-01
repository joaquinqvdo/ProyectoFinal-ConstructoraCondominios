package gestion;

import clases.Comprobante;
import clases.DetalleIngreso;
import clases.Proyecto;
import clases.RegistroAvance;
import java.util.Date;

public class GestionReportes {
    private GestionSistema gestion;

    public GestionReportes(GestionSistema gestion) { this.gestion = gestion; }

    // Unidad neta, adicionales, paquete, IGV, intereses y total efectivamente cobrado.
    public double[] calcularIngresos(String codigoProyecto, Date desde, Date hastaExclusiva) {
        double[] totales = new double[6];
        if (desde == null || hastaExclusiva == null || !desde.before(hastaExclusiva))
            throw new IllegalArgumentException("Revise el rango de fechas.");
        for (int i = 0; i < gestion.getTotalComprobantes(); i++) {
            Comprobante comprobante = gestion.getComprobantes()[i];
            if ((codigoProyecto == null || comprobante.getVenta().getProyecto().getCodigo().equalsIgnoreCase(codigoProyecto))
                    && !comprobante.getFecha().before(desde) && comprobante.getFecha().before(hastaExclusiva)) {
                DetalleIngreso detalle = new DetalleIngreso(comprobante);
                totales[0] += detalle.getUnidad();
                totales[1] += detalle.getAdicionales();
                totales[2] += detalle.getPaquete();
                totales[3] += detalle.getIgv();
                totales[4] += detalle.getInteres();
                totales[5] += comprobante.getMonto();
            }
        }
        for (int i = 0; i < totales.length; i++) totales[i] = Math.round(totales[i] * 100.0) / 100.0;
        return totales;
    }

    // Cantidad de registros y puntos porcentuales aportados al avance del proyecto.
    public double[] productividadIngeniero(String dniIngeniero, String codigoProyecto) {
        double[] resultado = new double[2];
        Proyecto proyecto = gestion.buscarProyecto(codigoProyecto);
        if (proyecto == null) return resultado;
        for (int i = 0; i < gestion.getTotalAvances(); i++) {
            RegistroAvance avance = gestion.getAvances()[i];
            if (avance.getDniIngeniero().equals(dniIngeniero)
                    && avance.getCodigoProyecto().equalsIgnoreCase(codigoProyecto)) {
                resultado[0]++;
                resultado[1] += avance.calcularAvanceAportado() / proyecto.getCantidadTorres();
            }
        }
        return resultado;
    }
}
