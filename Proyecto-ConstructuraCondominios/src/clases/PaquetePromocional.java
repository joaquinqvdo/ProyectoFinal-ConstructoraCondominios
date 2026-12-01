package clases;

public class PaquetePromocional {
    private String codigo;
    private String nombre;
    private String codigoProyecto;
    private Adicional[] adicionales;
    private int[] cantidades;
    private int totalAdicionales;
    private double precioPromocional;

    public PaquetePromocional(String codigo, String nombre, String codigoProyecto,
                              double precioPromocional) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.codigoProyecto = codigoProyecto;
        this.precioPromocional = precioPromocional;
        adicionales = new Adicional[20];
        cantidades = new int[20];
        totalAdicionales = 0;
    }

    public boolean agregarAdicional(Adicional adicional, int cantidad) {
        if (adicional == null || cantidad <= 0
                || !codigoProyecto.equalsIgnoreCase(adicional.getCodigoProyecto())) return false;
        for (int i = 0; i < totalAdicionales; i++) {
            if (adicionales[i].getCodigo().equalsIgnoreCase(adicional.getCodigo())) {
                if ((long) cantidades[i] + cantidad > Integer.MAX_VALUE) return false;
                cantidades[i] += cantidad;
                return true;
            }
        }
        if (totalAdicionales == adicionales.length) return false;
        adicionales[totalAdicionales] = adicional;
        cantidades[totalAdicionales] = cantidad;
        totalAdicionales++;
        return true;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCodigoProyecto() { return codigoProyecto; }
    public Adicional[] getAdicionales() { return adicionales; }
    public int[] getCantidades() { return cantidades; }
    public int getTotalAdicionales() { return totalAdicionales; }
    public double getPrecioPromocional() { return precioPromocional; }
    public void setPrecioPromocional(double precioPromocional) { this.precioPromocional = precioPromocional; }
}
