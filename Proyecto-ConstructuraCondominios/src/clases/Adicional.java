package clases;

public class Adicional {
    private String codigo;
    private String nombre;
    private double precio;
    private int cantidadDisponible;
    private String codigoProyecto;

    public Adicional(String codigo, String nombre, double precio,
                     int cantidadDisponible, String codigoProyecto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
        this.codigoProyecto = codigoProyecto;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }
    public String getCodigoProyecto() { return codigoProyecto; }
}
