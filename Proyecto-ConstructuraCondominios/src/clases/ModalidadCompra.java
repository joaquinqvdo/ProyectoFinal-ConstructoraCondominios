package clases;

public interface ModalidadCompra {
    String getNombre();
    double calcularBeneficio(double precioUnidad);
    double calcularCuotaInicialMinima(double totalVenta);
    boolean requiereDesembolsoBanco();
}
