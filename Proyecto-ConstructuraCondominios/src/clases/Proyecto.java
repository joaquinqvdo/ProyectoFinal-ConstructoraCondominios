package clases;

import java.util.Date;

public class Proyecto {
    private String codigo;
    private String nombre;
    private String direccion;
    private String distrito;
    private int cantidadTorres;
    private int cantidadPisos;
    private Date fechaEntrega;
    private UnidadInmobiliaria[] unidades;
    private int totalUnidades;
    private Torre[] torres;

    public Proyecto(String codigo, String nombre, String direccion, String distrito,
                    int cantidadTorres, int cantidadPisos, Date fechaEntrega) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.distrito = distrito;
        this.cantidadTorres = cantidadTorres;
        this.cantidadPisos = cantidadPisos;
        this.fechaEntrega = fechaEntrega;
        this.unidades = new UnidadInmobiliaria[200];
        this.totalUnidades = 0;
        this.torres = new Torre[cantidadTorres];
        for (int i = 0; i < cantidadTorres; i++) {
            String letra = String.valueOf((char) ('A' + i));
            torres[i] = new Torre(letra);
        }
    }

    public boolean actualizarDatos(Proyecto nuevo) {
        if (nuevo.getCantidadTorres() < 1 || nuevo.getCantidadTorres() > 10 || nuevo.getCantidadPisos() < 1 || nuevo.getCantidadPisos() > 30) return false;
        for (int i = 0; i < totalUnidades; i++) {
            UnidadInmobiliaria u = unidades[i];
            int indiceTorre = u.getTorre().toUpperCase().charAt(0) - 'A';
            if (indiceTorre < 0 || indiceTorre >= nuevo.getCantidadTorres()
                    || u.getPiso() > nuevo.getCantidadPisos()) return false;
        }
        Torre[] nuevasTorres = new Torre[nuevo.getCantidadTorres()];
        for (int i = 0; i < nuevasTorres.length; i++) {
            if (i < torres.length) nuevasTorres[i] = torres[i];
            else nuevasTorres[i] = new Torre(String.valueOf((char) ('A' + i)));
        }
        this.nombre = nuevo.getNombre();
        this.direccion = nuevo.getDireccion();
        this.distrito = nuevo.getDistrito();
        this.cantidadTorres = nuevo.getCantidadTorres();
        this.cantidadPisos = nuevo.getCantidadPisos();
        this.fechaEntrega = nuevo.getFechaEntrega();
        this.torres = nuevasTorres;
        return true;
    }

    private boolean datosUnidadValidos(UnidadInmobiliaria unidad) {
        return unidad != null && unidad.getCodigo() != null && !unidad.getCodigo().trim().isEmpty()
                && buscarTorre(unidad.getTorre()) != null && unidad.getPiso() >= 1
                && unidad.getPiso() <= cantidadPisos && unidad.getDormitorios() > 0
                && Double.isFinite(unidad.getAreaTechada()) && unidad.getAreaTechada() > 0
                && Double.isFinite(unidad.getAreaLibre()) && unidad.getAreaLibre() >= 0
                && Double.isFinite(unidad.getPrecioBaseM2()) && unidad.getPrecioBaseM2() > 0
                && Double.isFinite(unidad.calcularPrecio()) && unidad.calcularPrecio() > 0;
    }

    public boolean agregarUnidad(UnidadInmobiliaria unidad) {
        if (!datosUnidadValidos(unidad)) return false;
        if (totalUnidades == unidades.length || buscarUnidad(unidad.getCodigo()) != null) return false;
        unidades[totalUnidades] = unidad;
        totalUnidades++;
        return true;
    }

    public UnidadInmobiliaria buscarUnidad(String codigo) {
        for (int i = 0; i < totalUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(codigo)) return unidades[i];
        }
        return null;
    }

    public boolean actualizarUnidad(UnidadInmobiliaria unidad) {
        if (!datosUnidadValidos(unidad)) return false;
        for (int i = 0; i < totalUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(unidad.getCodigo())
                    && unidades[i].getEstado().equals("Disponible")) {
                unidades[i] = unidad;
                return true;
            }
        }
        return false;
    }

    public boolean eliminarUnidad(String codigo) {
        for (int i = 0; i < totalUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(codigo)
                    && unidades[i].getEstado().equals("Disponible")) {
                for (int j = i; j < totalUnidades - 1; j++) unidades[j] = unidades[j + 1];
                unidades[totalUnidades - 1] = null;
                totalUnidades--;
                return true;
            }
        }
        return false;
    }

    public Torre buscarTorre(String codigoTorre) {
        for (int i = 0; i < torres.length; i++) {
            if (torres[i].getCodigo().equalsIgnoreCase(codigoTorre)) return torres[i];
        }
        return null;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }
    public int getCantidadTorres() { return cantidadTorres; }
    public void setCantidadTorres(int cantidadTorres) { this.cantidadTorres = cantidadTorres; }
    public int getCantidadPisos() { return cantidadPisos; }
    public void setCantidadPisos(int cantidadPisos) { this.cantidadPisos = cantidadPisos; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date fechaEntrega) { this.fechaEntrega = fechaEntrega; }
    public UnidadInmobiliaria[] getUnidades() { return unidades; }
    public int getTotalUnidades() { return totalUnidades; }
    public Torre[] getTorres() { return torres; }
}
