package clases;

public abstract class UnidadInmobiliaria {
    protected String codigo;
    protected String torre;
    protected int piso;
    protected double areaTechada;
    protected double areaLibre;
    protected int dormitorios;
    protected String vista;
    protected double precioBaseM2;
    protected String estado;

    public UnidadInmobiliaria(String codigo, String torre, int piso,
                              double areaTechada, double areaLibre,
                              int dormitorios, String vista, double precioBaseM2) {
        this.codigo = codigo;
        this.torre = torre == null ? "" : torre.trim().toUpperCase(java.util.Locale.ROOT);
        this.piso = piso;
        this.areaTechada = areaTechada;
        this.areaLibre = areaLibre;
        this.dormitorios = dormitorios;
        this.vista = vista;
        this.precioBaseM2 = precioBaseM2;
        this.estado = "Disponible";
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTorre() {
        return torre;
    }

    public void setTorre(String torre) {
        this.torre = torre == null ? "" : torre.trim().toUpperCase(java.util.Locale.ROOT);
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public double getAreaTechada() {
        return areaTechada;
    }

    public void setAreaTechada(double areaTechada) {
        this.areaTechada = areaTechada;
    }

    public double getAreaLibre() {
        return areaLibre;
    }

    public void setAreaLibre(double areaLibre) {
        this.areaLibre = areaLibre;
    }

    public int getDormitorios() {
        return dormitorios;
    }

    public void setDormitorios(int dormitorios) {
        this.dormitorios = dormitorios;
    }

    public String getVista() {
        return vista;
    }

    public void setVista(String vista) {
        this.vista = vista;
    }

    public double getPrecioBaseM2() {
        return precioBaseM2;
    }

    public void setPrecioBaseM2(double precioBaseM2) {
        this.precioBaseM2 = precioBaseM2;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (this.estado.equals("Entregada") || estado == null) return;
        boolean valido = this.estado.equals("Disponible") ? estado.equals("Separada")
                : this.estado.equals("Separada") ? (estado.equals("Disponible") || estado.equals("Vendida"))
                : estado.equals("Entregada");
        if (valido) this.estado = estado;
    }

    public abstract String getTipo();
    public abstract double calcularPrecio();
}
