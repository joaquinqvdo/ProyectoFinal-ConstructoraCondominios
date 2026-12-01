package clases;

public class Duplex extends UnidadInmobiliaria {

    public Duplex(String codigo, String torre, int piso, double areaTechada,
                  double areaLibre, int dormitorios, String vista, double precioBaseM2) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBaseM2);
    }

    @Override
    public String getTipo() {
        return "Dúplex";
    }

    @Override
    public double calcularPrecio() {
        return areaTechada * precioBaseM2 + areaLibre * precioBaseM2 * 0.50;
    }
}
