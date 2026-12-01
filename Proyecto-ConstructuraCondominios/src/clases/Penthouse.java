package clases;

public class Penthouse extends UnidadInmobiliaria {

    public Penthouse(String codigo, String torre, int piso, double areaTechada,
                     double areaLibre, int dormitorios, String vista, double precioBaseM2) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBaseM2);
    }

    @Override
    public String getTipo() {
        return "Penthouse";
    }

    @Override
    public double calcularPrecio() {
        double base = areaTechada * precioBaseM2 + areaLibre * precioBaseM2 * 0.50;
        double recargoVista = vista.equalsIgnoreCase("Exterior") ? 0.10 : 0.05;
        double recargoAzotea = 0.15;
        return base + base * recargoVista + base * recargoAzotea;
    }
}
