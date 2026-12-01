package clases;

public class IngenieroResidente extends Empleado {
    private String cip;
    private String codigoProyecto;

    public IngenieroResidente(String dni, String nombres, String apellidos,
                              String usuario, String clave, String cip,
                              String codigoProyecto) {
        super(dni, nombres, apellidos, usuario, clave, "Ingeniero Residente");
        this.cip = cip;
        this.codigoProyecto = codigoProyecto;
    }

    public String getCip() { return cip; }
    public void setCip(String cip) { this.cip = cip; }
    public String getCodigoProyecto() { return codigoProyecto; }
    public void setCodigoProyecto(String codigoProyecto) { this.codigoProyecto = codigoProyecto; }

    @Override
    public String getDescripcionCargo() { return "Ingeniero Residente"; }
}
