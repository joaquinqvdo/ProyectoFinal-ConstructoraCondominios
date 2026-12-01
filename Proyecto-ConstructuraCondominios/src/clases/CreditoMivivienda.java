package clases;

public class CreditoMivivienda implements ModalidadCompra {
    private String nombre;
    private double valorMaximoReferencial;
    private double bonoReferencial;
    private double porcentajeCuotaInicial;

    public CreditoMivivienda(String nombre, double valorMaximoReferencial,
                             double bonoReferencial, double porcentajeCuotaInicial) {
        this.nombre = nombre;
        this.valorMaximoReferencial = valorMaximoReferencial;
        this.bonoReferencial = bonoReferencial;
        this.porcentajeCuotaInicial = porcentajeCuotaInicial;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double calcularBeneficio(double precioUnidad) {
        if (precioUnidad <= valorMaximoReferencial) {
            return bonoReferencial;
        }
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
