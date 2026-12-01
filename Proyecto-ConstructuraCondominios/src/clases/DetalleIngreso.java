package clases;

public class DetalleIngreso {
    private double unidad;
    private double adicionales;
    private double paquete;
    private double igv;
    private double interes;

    public DetalleIngreso(Comprobante comprobante) {
        Venta venta = comprobante.getVenta();
        double capital = comprobante.getMonto() - comprobante.getInteres();
        double proporcion = capital / venta.calcularTotalVenta();
        adicionales = redondear(venta.calcularPrecioAdicionales() * proporcion);
        paquete = redondear(venta.getPrecioPaqueteContratado() * proporcion);
        igv = comprobante.getIgv();
        // El residual de centavos se asigna a la unidad para que la fila cuadre.
        unidad = redondear(capital - adicionales - paquete - igv);
        interes = comprobante.getInteres();
    }

    private double redondear(double valor) { return Math.round(valor * 100.0) / 100.0; }
    public double getUnidad() { return unidad; }
    public double getAdicionales() { return adicionales; }
    public double getPaquete() { return paquete; }
    public double getIgv() { return igv; }
    public double getInteres() { return interes; }
    public double calcularTotal() {
        return redondear(unidad + adicionales + paquete + igv + interes);
    }
}
