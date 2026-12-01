package clases;

public class Flat extends UnidadInmobiliaria {

    public Flat(String codigo, String torre, int piso, double areaTechada,
                double areaLibre, int dormitorios, String vista, double precioBaseM2) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBaseM2);
    }

    @Override
    public String getTipo() {
        return "Flat";
    }

    @Override
    public double calcularPrecio() {
        double precio = areaTechada * precioBaseM2;
        if (piso >= 5) {
            precio = precio + precio * ((piso - 4) * 0.01);
        }
        return precio;
    }
}
