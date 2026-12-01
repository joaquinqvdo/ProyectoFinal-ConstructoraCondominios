package clases;

import java.util.Date;

public class RegistroAvance {
    private String dniIngeniero;
    private String codigoProyecto;
    private String codigoTorre;
    private String partida;
    private double porcentajeAnterior;
    private double porcentajeNuevo;
    private double peso;
    private Date fecha;

    public RegistroAvance(String dniIngeniero, String codigoProyecto, String codigoTorre,
                          String partida, double porcentajeAnterior, double porcentajeNuevo,
                          double peso, Date fecha) {
        this.dniIngeniero = dniIngeniero;
        this.codigoProyecto = codigoProyecto;
        this.codigoTorre = codigoTorre;
        this.partida = partida;
        this.porcentajeAnterior = porcentajeAnterior;
        this.porcentajeNuevo = porcentajeNuevo;
        this.peso = peso;
        this.fecha = fecha;
    }

    public String getDniIngeniero() { return dniIngeniero; }
    public String getCodigoProyecto() { return codigoProyecto; }
    public String getCodigoTorre() { return codigoTorre; }
    public String getPartida() { return partida; }
    public double getPorcentajeAnterior() { return porcentajeAnterior; }
    public double getPorcentajeNuevo() { return porcentajeNuevo; }
    public double getPeso() { return peso; }
    public Date getFecha() { return fecha; }
    public double calcularAvanceAportado() {
        return (porcentajeNuevo - porcentajeAnterior) * peso / 100.0;
    }
}
