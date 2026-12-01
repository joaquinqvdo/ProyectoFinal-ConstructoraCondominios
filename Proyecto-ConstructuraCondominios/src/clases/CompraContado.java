package clases;

public class CompraContado implements ModalidadCompra {
    private String nombre;
    private double porcentajeDescuento;

    public CompraContado(String nombre, double porcentajeDescuento) {
        this.nombre = nombre;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double calcularBeneficio(double precioUnidad) {
        return precioUnidad * porcentajeDescuento;
    }

    @Override
    public double calcularCuotaInicialMinima(double totalVenta) {
        return totalVenta;
    }

    @Override
    public boolean requiereDesembolsoBanco() {
        return false;
    }
}
