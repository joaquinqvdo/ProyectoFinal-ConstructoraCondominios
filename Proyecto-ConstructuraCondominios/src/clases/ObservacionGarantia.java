package clases;

import java.util.Date;

public class ObservacionGarantia {
    private String codigo;
    private Venta venta;
    private String descripcion;
    private Date fechaRegistro;
    private boolean cerrada;
    private String solucion;

    public ObservacionGarantia(String codigo, Venta venta, String descripcion, Date fechaRegistro) {
        this.codigo = codigo;
        this.venta = venta;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.cerrada = false;
        this.solucion = "";
    }

    public String getCodigo() { return codigo; }
    public Venta getVenta() { return venta; }
    public String getDescripcion() { return descripcion; }
    public Date getFechaRegistro() { return fechaRegistro; }
    public boolean isCerrada() { return cerrada; }
    public String getSolucion() { return solucion; }
    public void cerrar(String solucion) {
        this.solucion = solucion;
        this.cerrada = true;
    }
}
