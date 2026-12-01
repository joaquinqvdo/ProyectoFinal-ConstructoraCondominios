package clases;

import java.util.Date;

public class Comprobante {
    private String numero;
    private String tipo;
    private Date fecha;
    private Venta venta;
    private String concepto;
    private double monto;
    private double igv;
    private double interes;
    private String ruc;
    private String razonSocial;

    public Comprobante(String numero, String tipo, Date fecha, Venta venta,
                       String concepto, double monto, double igv, double interes,
                       String ruc, String razonSocial) {
        this.numero = numero;
        this.tipo = tipo;
        this.fecha = fecha;
        this.venta = venta;
        this.concepto = concepto;
        this.monto = monto;
        this.igv = igv;
        this.interes = interes;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public Date getFecha() { return fecha; }
    public Venta getVenta() { return venta; }
    public String getConcepto() { return concepto; }
    public double getMonto() { return monto; }
    public double getIgv() { return igv; }
    public double getInteres() { return interes; }
    public String getRuc() { return ruc; }
    public String getRazonSocial() { return razonSocial; }
}
