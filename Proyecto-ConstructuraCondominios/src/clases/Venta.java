package clases;

import java.util.Date;
import gestion.GestionSistema;

public class Venta {
    private String numeroContrato;
    private Cliente cliente;
    private Cliente[] copropietarios;
    private int totalCopropietarios;
    private Proyecto proyecto;
    private UnidadInmobiliaria unidad;
    private Adicional[] adicionales;
    private int[] cantidadesAdicionales;
    private int totalAdicionales;
    private PaquetePromocional paquete;
    private double montoSeparacion;
    private double cuotaInicial;
    private boolean cuotaInicialPagada;
    private int numeroCuotas;
    private Cuota[] cronograma;
    private String estado;
    private Date fechaSeparacion;
    private Date fechaContrato;
    private double desembolsoBanco;
    private AsesorInmobiliario asesor;
    private String[] historialEstados;
    private Date[] fechasEstados;
    private int totalEstados;
    private ModalidadCompra modalidadContratada;
    private boolean condicionesFijadas;
    private double precioUnidadContratado;
    private double beneficioContratado;
    private double precioAdicionalesContratado;
    private double precioPaqueteContratado;
    private double igvContratado;
    private double totalContratado;

    public Venta(String numeroContrato, Cliente cliente, Proyecto proyecto,
                 UnidadInmobiliaria unidad, double montoSeparacion,
                 double cuotaInicial, int numeroCuotas, Date fechaSeparacion,
                 AsesorInmobiliario asesor) {
        this.numeroContrato = numeroContrato;
        this.cliente = cliente;
        this.modalidadContratada = cliente.getModalidadCompra();
        this.proyecto = proyecto;
        this.unidad = unidad;
        this.montoSeparacion = montoSeparacion;
        this.cuotaInicial = cuotaInicial;
        this.numeroCuotas = numeroCuotas;
        this.fechaSeparacion = fechaSeparacion;
        this.asesor = asesor;
        this.estado = "Separada";
        this.copropietarios = new Cliente[5];
        this.adicionales = new Adicional[20];
        this.cantidadesAdicionales = new int[20];
        this.cronograma = new Cuota[24];
        this.totalCopropietarios = 0;
        this.totalAdicionales = 0;
        this.cuotaInicialPagada = false;
        this.desembolsoBanco = 0;
        this.historialEstados = new String[60];
        this.fechasEstados = new Date[60];
        this.totalEstados = 0;
        registrarHistorial("Separada");
    }

    private void registrarHistorial(String nuevoEstado) {
        if (totalEstados < historialEstados.length) {
            historialEstados[totalEstados] = nuevoEstado;
            fechasEstados[totalEstados] = new Date();
            totalEstados++;
        }
    }

    public void agregarCopropietario(Cliente cliente) {
        if (!condicionesFijadas && cliente != null && totalCopropietarios < copropietarios.length) {
            copropietarios[totalCopropietarios++] = cliente;
        }
    }

    public void agregarAdicional(Adicional adicional, int cantidad) {
        if (!condicionesFijadas && adicional != null && cantidad > 0 && totalAdicionales < adicionales.length) {
            adicionales[totalAdicionales] = adicional;
            cantidadesAdicionales[totalAdicionales] = cantidad;
            totalAdicionales++;
        }
    }

    public double calcularPrecioAdicionales() {
        if (condicionesFijadas) return precioAdicionalesContratado;
        double total = 0;
        for (int i = 0; i < totalAdicionales; i++) {
            total += adicionales[i].getPrecio() * cantidadesAdicionales[i];
        }
        return total;
    }

    public double calcularPrecioUnidad() { return condicionesFijadas ? precioUnidadContratado : unidad.calcularPrecio(); }

    public double calcularBeneficio() {
        return condicionesFijadas ? beneficioContratado : modalidadContratada.calcularBeneficio(unidad.calcularPrecio());
    }

    public double calcularIGV() {
        if (condicionesFijadas) return igvContratado;
        // Supuesto del caso: 50% del precio neto corresponde a construcción.
        double precioPaquete = paquete == null ? 0 : paquete.getPrecioPromocional();
        double precioNeto = calcularPrecioUnidad() + calcularPrecioAdicionales()
                + precioPaquete - calcularBeneficio();
        return redondear(precioNeto * 0.50 * GestionSistema.IGV);
    }

    public double calcularTotalVenta() {
        if (condicionesFijadas) return totalContratado;
        double precioPaquete = paquete == null ? 0 : paquete.getPrecioPromocional();
        return redondear(calcularPrecioUnidad() + calcularPrecioAdicionales()
                + precioPaquete - calcularBeneficio() + calcularIGV());
    }

    public void fijarCondiciones() {
        if (condicionesFijadas) return;
        precioUnidadContratado = calcularPrecioUnidad();
        beneficioContratado = calcularBeneficio();
        precioAdicionalesContratado = calcularPrecioAdicionales();
        precioPaqueteContratado = paquete == null ? 0 : paquete.getPrecioPromocional();
        igvContratado = redondear(calcularIGV());
        totalContratado = redondear(precioUnidadContratado + precioAdicionalesContratado
                + precioPaqueteContratado - beneficioContratado + igvContratado);
        condicionesFijadas = true;
    }

    private double redondear(double valor) { return Math.round(valor * 100.0) / 100.0; }
    public ModalidadCompra getModalidadContratada() { return modalidadContratada; }
    public double getPrecioPaqueteContratado() {
        return condicionesFijadas ? precioPaqueteContratado : (paquete == null ? 0 : paquete.getPrecioPromocional());
    }
    private boolean admiteCobroCuotas() {
        return estado.equals("Contrato Firmado") || estado.equals("En Morosidad");
    }

    public double calcularTotalPagado() {
        double total = montoSeparacion;
        if (cuotaInicialPagada) total += cuotaInicial - montoSeparacion;
        total += desembolsoBanco;
        for (int i = 0; i < numeroCuotas; i++) {
            if (cronograma[i] != null && cronograma[i].isPagada()
                    && !cronograma[i].isPagadaPorBanco()) {
                total += cronograma[i].getMonto() + cronograma[i].getInteresMora();
            }
        }
        return redondear(total);
    }

    public double calcularInteresesPagados() {
        double total = 0;
        for (int i = 0; i < numeroCuotas; i++) {
            if (cronograma[i] != null && cronograma[i].isPagada()) {
                total += cronograma[i].getInteresMora();
            }
        }
        return total;
    }

    public double calcularCapitalPagado() {
        return calcularTotalPagado() - calcularInteresesPagados();
    }

    public double calcularSaldoPendiente() {
        if (estado.equals("Desistida")) return 0;
        double saldo = Math.max(0, calcularTotalVenta() - calcularCapitalPagado());
        saldo += calcularInteresesPendientes(new Date());
        return redondear(Math.max(0, saldo));
    }

    public double calcularInteresesPendientes(Date fechaActual) {
        if (!admiteCobroCuotas()) return 0;
        double total = 0;
        for (int i = 0; i < numeroCuotas; i++) {
            if (cronograma[i] != null && !cronograma[i].isPagada()) {
                total += cronograma[i].calcularInteresMoraPendiente(fechaActual, GestionSistema.INTERES_MORA_MENSUAL);
            }
        }
        return total;
    }

    public int contarCuotasVencidas(Date fechaActual) {
        if (!admiteCobroCuotas()) return 0;
        int total = 0;
        for (int i = 0; i < numeroCuotas; i++) {
            if (cronograma[i] != null && !cronograma[i].isPagada()
                    && cronograma[i].getMonto() > 0
                    && cronograma[i].getFechaVencimiento().before(fechaActual)) total++;
        }
        return total;
    }

    public double calcularMontoVencido(Date fechaActual) {
        if (!admiteCobroCuotas()) return 0;
        double total = 0;
        for (int i = 0; i < numeroCuotas; i++) {
            if (cronograma[i] != null && !cronograma[i].isPagada()
                    && cronograma[i].getMonto() > 0
                    && cronograma[i].getFechaVencimiento().before(fechaActual)) {
                total += cronograma[i].getMonto()
                        + cronograma[i].calcularInteresMoraPendiente(fechaActual, GestionSistema.INTERES_MORA_MENSUAL);
            }
        }
        return total;
    }

    public String getNumeroContrato() { return numeroContrato; }
    public Cliente getCliente() { return cliente; }
    public Cliente[] getCopropietarios() { return copropietarios; }
    public int getTotalCopropietarios() { return totalCopropietarios; }
    public Proyecto getProyecto() { return proyecto; }
    public UnidadInmobiliaria getUnidad() { return unidad; }
    public Adicional[] getAdicionales() { return adicionales; }
    public int[] getCantidadesAdicionales() { return cantidadesAdicionales; }
    public int getTotalAdicionales() { return totalAdicionales; }
    public PaquetePromocional getPaquete() { return paquete; }
    public void setPaquete(PaquetePromocional paquete) { if (!condicionesFijadas) this.paquete = paquete; }
    public double getMontoSeparacion() { return montoSeparacion; }
    public double getCuotaInicial() { return cuotaInicial; }
    public boolean isCuotaInicialPagada() { return cuotaInicialPagada; }
    public void setCuotaInicialPagada(boolean cuotaInicialPagada) {
        if (!estado.equals("Entregada") && !estado.equals("Desistida")) this.cuotaInicialPagada = cuotaInicialPagada;
    }
    public int getNumeroCuotas() { return numeroCuotas; }
    public Cuota[] getCronograma() { return cronograma; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) {
        if (this.estado.equals("Entregada") || this.estado.equals("Desistida")) return;
        boolean valido = this.estado.equals("Separada")
                ? (estado.equals("Contrato Firmado") || estado.equals("Desistida"))
                : (estado.equals("Contrato Firmado") || estado.equals("En Morosidad") || estado.equals("Entregada"));
        if (!valido) return;
        if (this.estado == null || !this.estado.equals(estado)) {
            this.estado = estado;
            registrarHistorial(estado);
        }
    }
    public String[] getHistorialEstados() { return historialEstados; }
    public Date[] getFechasEstados() { return fechasEstados; }
    public int getTotalEstados() { return totalEstados; }
    public Date getFechaSeparacion() { return fechaSeparacion; }
    public Date getFechaContrato() { return fechaContrato; }
    public void setFechaContrato(Date fechaContrato) {
        if (!estado.equals("Entregada") && !estado.equals("Desistida")) this.fechaContrato = fechaContrato;
    }
    public double getDesembolsoBanco() { return desembolsoBanco; }
    public void setDesembolsoBanco(double desembolsoBanco) {
        if (Double.isFinite(desembolsoBanco) && desembolsoBanco >= 0 && !estado.equals("Entregada") && !estado.equals("Desistida"))
            this.desembolsoBanco = desembolsoBanco;
    }
    public AsesorInmobiliario getAsesor() { return asesor; }
}
