package clases;

import java.util.Date;

public class Cuota {
    private int numero;
    private Date fechaVencimiento;
    private double monto;
    private boolean pagada;
    private Date fechaPago;
    private double interesMora;
    private boolean pagadaPorBanco;

    public Cuota(int numero, Date fechaVencimiento, double monto) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.monto = monto;
        this.pagada = monto == 0;
        this.interesMora = 0;
        this.pagadaPorBanco = false;
    }

    public int getNumero() { return numero; }
    public Date getFechaVencimiento() { return fechaVencimiento; }
    public double getMonto() { return monto; }
    public boolean isPagada() { return pagada; }
    public Date getFechaPago() { return fechaPago; }
    public double getInteresMora() { return interesMora; }
    public boolean isPagadaPorBanco() { return pagadaPorBanco; }
    public void setInteresMora(double interesMora) { this.interesMora = interesMora; }

    public double calcularInteresMoraPendiente(Date fechaActual, double tasaMensual) {
        if (pagada || !fechaVencimiento.before(fechaActual)) return interesMora;
        long dias = (fechaActual.getTime() - fechaVencimiento.getTime()) / (1000L * 60 * 60 * 24);
        return Math.round(monto * tasaMensual * dias / 30.0 * 100.0) / 100.0;
    }

    public void registrarPago(Date fechaPago) {
        this.pagada = true;
        this.fechaPago = fechaPago;
        this.pagadaPorBanco = false;
    }

    public void registrarPagoBanco(Date fechaPago) {
        this.pagada = true;
        this.fechaPago = fechaPago;
        this.pagadaPorBanco = true;
    }
}
