package clases;

public class PartidaObra {
    private String nombre;
    private double peso;
    private double porcentaje;

    public PartidaObra(String nombre, double peso, double porcentaje) {
        this.nombre = nombre;
        this.peso = peso;
        this.porcentaje = porcentaje;
    }

    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
    public double getPorcentaje() { return porcentaje; }
    public void setPorcentaje(double porcentaje) {
        if (!Double.isFinite(porcentaje) || porcentaje < 0 || porcentaje > 100)
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100.");
        this.porcentaje = porcentaje;
    }
}
