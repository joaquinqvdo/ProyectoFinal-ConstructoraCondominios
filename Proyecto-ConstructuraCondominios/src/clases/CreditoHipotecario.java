package clases;

public class CreditoHipotecario implements ModalidadCompra {
    private String nombre;
    private double porcentajeCuotaInicial;

    public CreditoHipotecario(String nombre, double porcentajeCuotaInicial) {
        this.nombre = nombre;
        this.porcentajeCuotaInicial = porcentajeCuotaInicial;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double calcularBeneficio(double precioUnidad) {
        return 0;
    }

    @Override
    public double calcularCuotaInicialMinima(double totalVenta) {
        return totalVenta * porcentajeCuotaInicial;
    }

    @Override
    public boolean requiereDesembolsoBanco() {
        return true;
    }
}
