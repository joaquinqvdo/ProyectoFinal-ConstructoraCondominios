package gestion;

import clases.*;
import java.util.Calendar;
import java.util.Date;

public class GestionSistema {
    private Empleado[] empleados;
    private int totalEmpleados;
    private Proyecto[] proyectos;
    private int totalProyectos;
    private Cliente[] clientes;
    private int totalClientes;
    private ModalidadCompra[] modalidadesCompra;
    private Adicional[] adicionales;
    private int totalAdicionales;
    private PaquetePromocional[] paquetes;
    private int totalPaquetes;
    private Venta[] ventas;
    private int totalVentas;
    private Comprobante[] comprobantes;
    private int totalComprobantes;
    private ObservacionGarantia[] observaciones;
    private int totalObservaciones;
    private int correlativoContrato;
    private int correlativoComprobante;
    private int correlativoObservacion;
    private RegistroAvance[] avances;
    private int totalAvances;

    // Parámetros académicos referenciales porque el caso no fija porcentajes ni tasas.
    public static final double IGV = 0.18;
    public static final double INTERES_MORA_MENSUAL = 0.015;

    public GestionSistema() {
        avances = new RegistroAvance[10000];
        totalAvances = 0;
        empleados = new Empleado[50];
        proyectos = new Proyecto[20];
        clientes = new Cliente[100];
        modalidadesCompra = new ModalidadCompra[3];
        modalidadesCompra[0] = new CompraContado("Contado", 0.05);
        modalidadesCompra[1] = new CreditoHipotecario("Crédito Hipotecario", 0.10);
        modalidadesCompra[2] = new CreditoMivivienda("Crédito Mivivienda", 435000.00, 25000.00, 0.075);
        adicionales = new Adicional[100];
        paquetes = new PaquetePromocional[50];
        ventas = new Venta[200];
        comprobantes = new Comprobante[6000];
        observaciones = new ObservacionGarantia[200];
        totalEmpleados = totalProyectos = totalClientes = totalAdicionales = 0;
        totalPaquetes = totalVentas = totalComprobantes = totalObservaciones = 0;
        correlativoContrato = 1;
        correlativoComprobante = 1;
        correlativoObservacion = 1;
        cargarDatosIniciales();
    }

    private Date fecha(int dias) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_MONTH, dias);
        return c.getTime();
    }

    private void cargarDatosIniciales() {
        registrarEmpleado(new Administrador("70000001", "Luis", "Administrador", "admin", "123456"));
        registrarEmpleado(new AsesorInmobiliario("70000002", "Ana", "Torres", "asesor", "111111"));
        registrarEmpleado(new AsesorInmobiliario("70000003", "Carlos", "Mendoza", "asesor2", "222222"));

        Proyecto p1 = new Proyecto("P001", "Condominio Los Álamos", "Av. Primavera 1250", "Surco", 2, 8, fecha(240));
        Proyecto p2 = new Proyecto("P002", "Residencial Vista Mar", "Av. La Paz 850", "San Miguel", 2, 10, fecha(300));
        Proyecto p3 = new Proyecto("P003", "Edificio Parque Central", "Av. Brasil 1450", "Jesús María", 1, 9, fecha(270));
        registrarProyecto(p1);
        registrarProyecto(p2);
        registrarProyecto(p3);
        registrarEmpleado(new IngenieroResidente("70000004", "Marco", "Salazar", "ingeniero", "333333", "CIP-10001", "P001"));
        registrarEmpleado(new IngenieroResidente("70000005", "Rosa", "Paredes", "ingeniera2", "444444", "CIP-10002", "P002"));


        p1.agregarUnidad(new Flat("A-301", "A", 3, 82, 0, 3, "Exterior", 5200));
        p1.agregarUnidad(new Flat("A-501", "A", 5, 90, 0, 3, "Interior", 5200));
        p1.agregarUnidad(new Duplex("A-601", "A", 6, 110, 24, 3, "Exterior", 5200));
        p1.agregarUnidad(new Penthouse("B-801", "B", 8, 145, 45, 4, "Exterior", 5600));
        p1.agregarUnidad(new Flat("B-402", "B", 4, 75, 0, 2, "Interior", 5200));

        p2.agregarUnidad(new Flat("A-202", "A", 2, 78, 0, 2, "Exterior", 4900));
        p2.agregarUnidad(new Flat("A-602", "A", 6, 95, 0, 3, "Exterior", 4900));
        p2.agregarUnidad(new Duplex("B-701", "B", 7, 120, 30, 3, "Exterior", 5100));
        p2.agregarUnidad(new Penthouse("B-1001", "B", 10, 150, 50, 4, "Exterior", 5500));

        p3.agregarUnidad(new Flat("A-301", "A", 3, 80, 0, 3, "Interior", 4700));
        p3.agregarUnidad(new Flat("A-501", "A", 5, 88, 0, 3, "Exterior", 4700));
        p3.agregarUnidad(new Duplex("A-801", "A", 8, 115, 28, 3, "Exterior", 4900));

        // Avances iniciales de ejemplo para mostrar el tablero de obra.
        registrarAvance("P001", "A", "Estructuras", 100, "ingeniero");
        registrarAvance("P001", "A", "Albañilería", 100, "ingeniero");
        registrarAvance("P001", "A", "Instalaciones", 80, "ingeniero");
        registrarAvance("P001", "A", "Acabados", 40, "ingeniero");
        registrarAvance("P001", "B", "Estructuras", 65, "ingeniero");
        registrarAvance("P001", "B", "Albañilería", 30, "ingeniero");
        registrarAvance("P002", "A", "Estructuras", 100, "ingeniera2");
        registrarAvance("P002", "A", "Albañilería", 100, "ingeniera2");
        registrarAvance("P002", "A", "Instalaciones", 100, "ingeniera2");
        registrarAvance("P002", "A", "Acabados", 100, "ingeniera2");

        registrarCliente(new Cliente("45678901", "María", "Rojas",
                "987654321", "maria@mail.com", 9500, modalidadesCompra[1]));
        registrarCliente(new Cliente("45678902", "Pedro", "García", "Casado", "45678903", "Ana Ruiz",
                "987654322", "pedro@mail.com", 14000, modalidadesCompra[0]));
        registrarCliente(new Cliente("45678904", "Lucía", "Fernández",
                "987654323", "lucia@mail.com", 8200, modalidadesCompra[2]));
        registrarCliente(new Cliente("45678905", "Jorge", "Vargas", "Casado", "45678906", "Rosa León",
                "987654324", "jorge@mail.com", 11000, modalidadesCompra[1]));

        registrarAdicional(new Adicional("AD001", "Estacionamiento", 35000, 8, "P001"));
        registrarAdicional(new Adicional("AD002", "Depósito", 12000, 10, "P001"));
        registrarAdicional(new Adicional("AD003", "Cocina equipada", 8500, 6, "P001"));
        registrarAdicional(new Adicional("AD004", "Closets adicionales", 4200, 12, "P001"));
        registrarAdicional(new Adicional("AD005", "Estacionamiento", 33000, 8, "P002"));
        registrarAdicional(new Adicional("AD006", "Depósito", 11000, 10, "P002"));
        registrarAdicional(new Adicional("AD007", "Pisos de porcelanato", 5500, 10, "P002"));
        registrarAdicional(new Adicional("AD008", "Estacionamiento", 30000, 6, "P003"));

        PaquetePromocional pack1 = new PaquetePromocional("PK001", "Pack Full Equipado", "P001", 14500);
        pack1.agregarAdicional(buscarAdicional("AD003"), 1);
        pack1.agregarAdicional(buscarAdicional("AD004"), 1);
        registrarPaquete(pack1);
        PaquetePromocional pack2 = new PaquetePromocional("PK002", "Pack Familia", "P001", 52000);
        pack2.agregarAdicional(buscarAdicional("AD001"), 2);
        registrarPaquete(pack2);
        PaquetePromocional pack3 = new PaquetePromocional("PK003", "Pack Acabados", "P002", 8900);
        pack3.agregarAdicional(buscarAdicional("AD007"), 1);
        registrarPaquete(pack3);
    }

    private boolean textoValido(String valor) { return valor != null && !valor.trim().isEmpty(); }
    private boolean dineroValido(double valor) { return Double.isFinite(valor) && valor >= 0; }
    private double redondear(double valor) { return Math.round(valor * 100.0) / 100.0; }

    private int contarAdministradores() {
        int total = 0;
        for (int i = 0; i < totalEmpleados; i++)
            if (empleados[i] instanceof Administrador) total++;
        return total;
    }

    private boolean empleadoConMovimientos(String dni) {
        for (int i = 0; i < totalVentas; i++)
            if (ventas[i].getAsesor().getDni().equals(dni)) return true;
        for (int i = 0; i < totalAvances; i++)
            if (avances[i].getDniIngeniero().equals(dni)) return true;
        return false;
    }

    private boolean empleadoValido(Empleado empleado) {
        if (empleado == null || empleado.getDni() == null || !empleado.getDni().matches("[0-9]{8}")
                || !textoValido(empleado.getNombres()) || !textoValido(empleado.getApellidos())
                || !textoValido(empleado.getUsuario()) || !textoValido(empleado.getClave())) return false;
        if (empleado instanceof IngenieroResidente) {
            IngenieroResidente ingeniero = (IngenieroResidente) empleado;
            return textoValido(ingeniero.getCip()) && textoValido(ingeniero.getCodigoProyecto())
                    && buscarProyecto(ingeniero.getCodigoProyecto()) != null;
        }
        return empleado instanceof Administrador || empleado instanceof AsesorInmobiliario;
    }

    private boolean proyectoValido(Proyecto proyecto) {
        return proyecto != null && textoValido(proyecto.getCodigo()) && textoValido(proyecto.getNombre())
                && textoValido(proyecto.getDireccion()) && textoValido(proyecto.getDistrito())
                && proyecto.getFechaEntrega() != null && proyecto.getCantidadTorres() >= 1
                && proyecto.getCantidadTorres() <= 10 && proyecto.getCantidadPisos() >= 1
                && proyecto.getCantidadPisos() <= 30;
    }

    private boolean clienteValido(Cliente cliente) {
        if (cliente == null || cliente.getDni() == null || !cliente.getDni().matches("[0-9]{8}")
                || !textoValido(cliente.getNombres()) || !textoValido(cliente.getApellidos())
                || cliente.getTelefono() == null || !cliente.getTelefono().matches("[0-9]{9}")
                || !textoValido(cliente.getCorreo()) || !cliente.getCorreo().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")
                || !Double.isFinite(cliente.getIngresoMensualFamiliar()) || cliente.getIngresoMensualFamiliar() <= 0
                || cliente.getModalidadCompra() == null || !textoValido(cliente.getEstadoCivil())) return false;
        if (cliente.getEstadoCivil().equals("Casado")) {
            return cliente.getDniConyuge() != null && cliente.getDniConyuge().matches("[0-9]{8}")
                    && !cliente.getDniConyuge().equals(cliente.getDni()) && textoValido(cliente.getNombreConyuge());
        }
        return true;
    }

    private boolean adicionalValido(Adicional adicional) {
        return adicional != null && textoValido(adicional.getCodigo()) && textoValido(adicional.getNombre())
                && Double.isFinite(adicional.getPrecio()) && adicional.getPrecio() > 0
                && adicional.getCantidadDisponible() >= 0 && buscarProyecto(adicional.getCodigoProyecto()) != null;
    }

    public Usuario validarLogin(String usuario, String clave) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getUsuario().equals(usuario)
                    && empleados[i].getClave().equals(clave)) return empleados[i];
        }
        return null;
    }

    public Empleado buscarEmpleado(String dni) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equals(dni)) return empleados[i];
        }
        return null;
    }

    public Empleado buscarEmpleadoUsuario(String usuario) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(usuario)) return empleados[i];
        }
        return null;
    }

    public boolean registrarEmpleado(Empleado empleado) {
        if (!empleadoValido(empleado)) return false;
        if (totalEmpleados == empleados.length || buscarEmpleado(empleado.getDni()) != null
                || buscarEmpleadoUsuario(empleado.getUsuario()) != null) return false;
        empleados[totalEmpleados++] = empleado;
        return true;
    }

    public boolean actualizarEmpleado(Empleado empleado) {
        if (!empleadoValido(empleado)) return false;
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equals(empleado.getDni())) {
                if (empleadoConMovimientos(empleado.getDni()) && !empleados[i].getRol().equals(empleado.getRol())) return false;
                if (empleados[i] instanceof Administrador && !(empleado instanceof Administrador)
                        && contarAdministradores() == 1) return false;
                for (int j = 0; j < totalEmpleados; j++) {
                    if (j != i && empleados[j].getUsuario().equalsIgnoreCase(empleado.getUsuario())) return false;
                }
                empleados[i] = empleado;
                return true;
            }
        }
        return false;
    }

    public boolean eliminarEmpleado(String dni) {
        if (totalEmpleados <= 1) return false;
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equals(dni)) {
                if (empleadoConMovimientos(dni) || (empleados[i] instanceof Administrador && contarAdministradores() == 1)) return false;
                for (int j = i; j < totalEmpleados - 1; j++) empleados[j] = empleados[j + 1];
                empleados[--totalEmpleados] = null;
                return true;
            }
        }
        return false;
    }

    public Proyecto buscarProyecto(String codigo) {
        for (int i = 0; i < totalProyectos; i++) {
            if (proyectos[i].getCodigo().equalsIgnoreCase(codigo)) return proyectos[i];
        }
        return null;
    }

    public boolean registrarProyecto(Proyecto proyecto) {
        if (!proyectoValido(proyecto)) return false;
        if (totalProyectos == proyectos.length || buscarProyecto(proyecto.getCodigo()) != null) return false;
        proyectos[totalProyectos++] = proyecto;
        return true;
    }

    public boolean actualizarProyecto(Proyecto proyecto) {
        if (!proyectoValido(proyecto)) return false;
        for (int i = 0; i < totalProyectos; i++) {
            if (proyectos[i].getCodigo().equalsIgnoreCase(proyecto.getCodigo())) {
                return proyectos[i].actualizarDatos(proyecto);
            }
        }
        return false;
    }

    public boolean eliminarProyecto(String codigo) {
        for (int i = 0; i < totalProyectos; i++) {
            if (proyectos[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = 0; j < totalAvances; j++)
                    if (avances[j].getCodigoProyecto().equalsIgnoreCase(codigo)) return false;
                for (int j = 0; j < totalVentas; j++) {
                    if (ventas[j].getProyecto() == proyectos[i]) return false;
                }
                for (int j = 0; j < totalEmpleados; j++) {
                    if (empleados[j] instanceof IngenieroResidente
                            && ((IngenieroResidente)empleados[j]).getCodigoProyecto().equalsIgnoreCase(codigo)) return false;
                }
                for (int j = 0; j < totalAdicionales; j++) {
                    if (adicionales[j].getCodigoProyecto().equalsIgnoreCase(codigo)) return false;
                }
                for (int j = 0; j < totalPaquetes; j++) {
                    if (paquetes[j].getCodigoProyecto().equalsIgnoreCase(codigo)) return false;
                }
                for (int j = i; j < totalProyectos - 1; j++) proyectos[j] = proyectos[j + 1];
                proyectos[--totalProyectos] = null;
                return true;
            }
        }
        return false;
    }

    public boolean registrarUnidad(String codigoProyecto, UnidadInmobiliaria unidad) {
        Proyecto proyecto = buscarProyecto(codigoProyecto);
        return proyecto != null && unidad != null && unidad.getPiso() <= proyecto.getCantidadPisos()
                && proyecto.agregarUnidad(unidad);
    }

    public boolean actualizarUnidad(String codigoProyecto, UnidadInmobiliaria unidad) {
        Proyecto proyecto = buscarProyecto(codigoProyecto);
        return proyecto != null && proyecto.actualizarUnidad(unidad);
    }

    public boolean eliminarUnidad(String codigoProyecto, String codigoUnidad) {
        Proyecto proyecto = buscarProyecto(codigoProyecto);
        return proyecto != null && proyecto.eliminarUnidad(codigoUnidad);
    }

    public Cliente buscarCliente(String dni) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDni().equals(dni)) return clientes[i];
        }
        return null;
    }

    public boolean registrarCliente(Cliente cliente) {
        if (!clienteValido(cliente)) return false;
        if (totalClientes == clientes.length || buscarCliente(cliente.getDni()) != null) return false;
        clientes[totalClientes++] = cliente;
        return true;
    }

    public boolean actualizarCliente(Cliente cliente) {
        if (!clienteValido(cliente)) return false;
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDni().equals(cliente.getDni())) {
                clientes[i].setNombres(cliente.getNombres());
                clientes[i].setApellidos(cliente.getApellidos());
                clientes[i].setEstadoCivil(cliente.getEstadoCivil());
                clientes[i].setDniConyuge(cliente.getDniConyuge());
                clientes[i].setNombreConyuge(cliente.getNombreConyuge());
                clientes[i].setTelefono(cliente.getTelefono());
                clientes[i].setCorreo(cliente.getCorreo());
                clientes[i].setIngresoMensualFamiliar(cliente.getIngresoMensualFamiliar());
                clientes[i].setModalidadCompra(cliente.getModalidadCompra());
                return true;
            }
        }
        return false;
    }

    public boolean eliminarCliente(String dni) {
        for (int i = 0; i < totalVentas; i++) {
            if (ventas[i].getCliente().getDni().equals(dni)) return false;
            for (int j = 0; j < ventas[i].getTotalCopropietarios(); j++) {
                if (ventas[i].getCopropietarios()[j].getDni().equals(dni)) return false;
            }
        }
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDni().equals(dni)) {
                for (int j = i; j < totalClientes - 1; j++) clientes[j] = clientes[j + 1];
                clientes[--totalClientes] = null;
                return true;
            }
        }
        return false;
    }

    public Adicional buscarAdicional(String codigo) {
        for (int i = 0; i < totalAdicionales; i++) {
            if (adicionales[i].getCodigo().equalsIgnoreCase(codigo)) return adicionales[i];
        }
        return null;
    }

    public boolean registrarAdicional(Adicional adicional) {
        if (!adicionalValido(adicional)) return false;
        if (totalAdicionales == adicionales.length || buscarAdicional(adicional.getCodigo()) != null
                || buscarProyecto(adicional.getCodigoProyecto()) == null) return false;
        adicionales[totalAdicionales++] = adicional;
        return true;
    }

    public boolean actualizarAdicional(Adicional adicional) {
        if (!adicionalValido(adicional)) return false;
        for (int i = 0; i < totalAdicionales; i++) {
            if (adicionales[i].getCodigo().equalsIgnoreCase(adicional.getCodigo())) {
                if (!adicionales[i].getCodigoProyecto().equalsIgnoreCase(adicional.getCodigoProyecto())) return false;
                adicionales[i].setNombre(adicional.getNombre());
                adicionales[i].setPrecio(adicional.getPrecio());
                adicionales[i].setCantidadDisponible(adicional.getCantidadDisponible());
                return true;
            }
        }
        return false;
    }

    public boolean eliminarAdicional(String codigo) {
        for (int i = 0; i < totalVentas; i++) {
            Venta venta = ventas[i];
            for (int j = 0; j < venta.getTotalAdicionales(); j++)
                if (venta.getAdicionales()[j].getCodigo().equalsIgnoreCase(codigo)) return false;
        }
        for (int i = 0; i < totalPaquetes; i++) {
            for (int j = 0; j < paquetes[i].getTotalAdicionales(); j++) {
                if (paquetes[i].getAdicionales()[j].getCodigo().equalsIgnoreCase(codigo)) return false;
            }
        }
        for (int i = 0; i < totalAdicionales; i++) {
            if (adicionales[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalAdicionales - 1; j++) adicionales[j] = adicionales[j + 1];
                adicionales[--totalAdicionales] = null;
                return true;
            }
        }
        return false;
    }

    public PaquetePromocional buscarPaquete(String codigo) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) return paquetes[i];
        }
        return null;
    }

    public boolean registrarPaquete(PaquetePromocional paquete) {
        if (!paqueteValido(paquete)) return false;
        if (totalPaquetes == paquetes.length || buscarPaquete(paquete.getCodigo()) != null
                || buscarProyecto(paquete.getCodigoProyecto()) == null
                || paquete.getTotalAdicionales() == 0) return false;
        for (int i = 0; i < paquete.getTotalAdicionales(); i++) {
            if (paquete.getAdicionales()[i] == null
                    || !paquete.getAdicionales()[i].getCodigoProyecto().equalsIgnoreCase(paquete.getCodigoProyecto())) return false;
        }
        paquetes[totalPaquetes++] = paquete;
        return true;
    }

    public boolean actualizarPaquete(PaquetePromocional paquete) {
        if (!paqueteValido(paquete)) return false;
        if (paquete.getTotalAdicionales() == 0) return false;
        for (int i = 0; i < paquete.getTotalAdicionales(); i++) {
            if (paquete.getAdicionales()[i] == null
                    || !paquete.getAdicionales()[i].getCodigoProyecto().equalsIgnoreCase(paquete.getCodigoProyecto())) return false;
        }
        for (int i = 0; i < totalVentas; i++) {
            if (ventas[i].getPaquete() != null
                    && ventas[i].getPaquete().getCodigo().equalsIgnoreCase(paquete.getCodigo())) return false;
        }
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(paquete.getCodigo())) {
                paquetes[i] = paquete;
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPaquete(String codigo) {
        for (int j = 0; j < totalVentas; j++) {
            if (ventas[j].getPaquete() != null
                    && ventas[j].getPaquete().getCodigo().equalsIgnoreCase(codigo)) return false;
        }
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < totalPaquetes - 1; j++) paquetes[j] = paquetes[j + 1];
                paquetes[--totalPaquetes] = null;
                return true;
            }
        }
        return false;
    }

    private boolean paqueteValido(PaquetePromocional paquete) {
        if (paquete == null || !textoValido(paquete.getCodigo()) || !textoValido(paquete.getNombre())
                || !Double.isFinite(paquete.getPrecioPromocional()) || paquete.getPrecioPromocional() <= 0
                || buscarProyecto(paquete.getCodigoProyecto()) == null || paquete.getTotalAdicionales() == 0) return false;
        for (int i = 0; i < paquete.getTotalAdicionales(); i++) {
            Adicional adicional = paquete.getAdicionales()[i];
            if (adicional == null || buscarAdicional(adicional.getCodigo()) != adicional
                    || !adicional.getCodigoProyecto().equalsIgnoreCase(paquete.getCodigoProyecto())
                    || paquete.getCantidades()[i] <= 0) return false;
            for (int j = 0; j < i; j++)
                if (paquete.getAdicionales()[j].getCodigo().equalsIgnoreCase(adicional.getCodigo())) return false;
        }
        return true;
    }

    private boolean validarStockPaquete(PaquetePromocional paquete) {
        if (paquete == null) return true;
        if (!paqueteValido(paquete)) return false;
        for (int i = 0; i < paquete.getTotalAdicionales(); i++) {
            Adicional ad = paquete.getAdicionales()[i];
            if (ad.getCantidadDisponible() < paquete.getCantidades()[i]) return false;
        }
        return true;
    }

    private void descontarStockPaquete(PaquetePromocional paquete) {
        if (paquete == null) return;
        for (int i = 0; i < paquete.getTotalAdicionales(); i++) {
            Adicional ad = paquete.getAdicionales()[i];
            ad.setCantidadDisponible(ad.getCantidadDisponible() - paquete.getCantidades()[i]);
        }
    }

    private void devolverStockPaquete(PaquetePromocional paquete) {
        if (paquete == null) return;
        for (int i = 0; i < paquete.getTotalAdicionales(); i++) {
            Adicional ad = paquete.getAdicionales()[i];
            ad.setCantidadDisponible(ad.getCantidadDisponible() + paquete.getCantidades()[i]);
        }
    }

    private void crearComprobante(Venta venta, String tipo, String concepto,
                                  double monto, double interes, String ruc, String razonSocial) {
        String prefijo = tipo.equals("Factura") ? "F001-" : "B001-";
        String numero = prefijo + String.format("%06d", correlativoComprobante++);
        double proporcionConstruccion = venta.calcularTotalVenta() == 0 ? 0
                : venta.calcularIGV() / venta.calcularTotalVenta();
        double capitalEmitido = 0;
        for (int i = 0; i < totalComprobantes; i++)
            if (comprobantes[i].getVenta() == venta)
                capitalEmitido += comprobantes[i].getMonto() - comprobantes[i].getInteres();
        double capitalActual = Math.max(0, monto - interes);
        // El IGV acumulado se redondea una sola vez y cada comprobante toma la diferencia.
        double igvPago = redondear(redondear(capitalEmitido + capitalActual) * proporcionConstruccion)
                - redondear(redondear(capitalEmitido) * proporcionConstruccion);
        igvPago = redondear(igvPago);
        comprobantes[totalComprobantes++] = new Comprobante(numero, tipo, new Date(),
                venta, concepto, monto, igvPago, interes, ruc, razonSocial);
    }

    private String validarComprobante(String tipo, String ruc, String razonSocial) {
        if (!"Factura".equals(tipo) && !"Boleta".equals(tipo)) return "Seleccione Boleta o Factura.";
        if (tipo.equals("Factura")) {
            if (ruc == null || !ruc.matches("[0-9]{11}")) return "Para emitir factura ingrese un RUC válido de 11 dígitos.";
            if (razonSocial == null || razonSocial.trim().isEmpty()) return "Para emitir factura ingrese la razón social.";
        }
        return "";
    }

    public String registrarVenta(String dniCliente, String codigoProyecto, String codigoUnidad,
                                 String[] codigosAdicionales, int[] cantidades,
                                 String codigoPaquete, double montoSeparacion,
                                 double cuotaInicial, int numeroCuotas,
                                 String dniCopropietario, AsesorInmobiliario asesor) {
        return registrarVenta(dniCliente, codigoProyecto, codigoUnidad, codigosAdicionales,
                cantidades, codigoPaquete, montoSeparacion, cuotaInicial, numeroCuotas,
                dniCopropietario, asesor, "Boleta", "", "");
    }

    public String registrarVenta(String dniCliente, String codigoProyecto, String codigoUnidad,
                                 String[] codigosAdicionales, int[] cantidades,
                                 String codigoPaquete, double montoSeparacion,
                                 double cuotaInicial, int numeroCuotas,
                                 String dniCopropietario, AsesorInmobiliario asesor,
                                 String tipoComprobante, String ruc, String razonSocial) {
        if (!dineroValido(montoSeparacion) || !dineroValido(cuotaInicial))
            return "La separación y la cuota inicial deben ser importes finitos válidos.";
        if (asesor == null || !(buscarEmpleado(asesor.getDni()) instanceof AsesorInmobiliario))
            return "Se requiere un asesor inmobiliario vigente para registrar la venta.";
        if (codigosAdicionales != null && (cantidades == null || cantidades.length != codigosAdicionales.length))
            return "Cada adicional debe tener una cantidad.";
        if (totalComprobantes == comprobantes.length) return "Se alcanzó el límite de comprobantes.";
        montoSeparacion = redondear(montoSeparacion);
        cuotaInicial = redondear(cuotaInicial);
        String errorComprobante = validarComprobante(tipoComprobante, ruc, razonSocial);
        if (!errorComprobante.isEmpty()) return errorComprobante;
        actualizarEstados();
        Cliente cliente = buscarCliente(dniCliente);
        Proyecto proyecto = buscarProyecto(codigoProyecto);
        if (cliente == null) return "No existe el cliente indicado.";
        if (proyecto == null) return "No existe el proyecto indicado.";
        UnidadInmobiliaria unidad = proyecto.buscarUnidad(codigoUnidad);
        if (unidad == null) return "No existe la unidad en el proyecto seleccionado.";
        if (!unidad.getEstado().equals("Disponible")) return "El departamento " + codigoUnidad + " de la Torre "
                + unidad.getTorre() + " ya fue separado o vendido.";
        if (numeroCuotas < 1 || numeroCuotas > 24) return "El número de cuotas debe estar entre 1 y 24.";
        if (montoSeparacion <= 0) return "Ingrese un pago de separación mayor que cero.";
        if (cuotaInicial < montoSeparacion) return "La cuota inicial debe incluir como mínimo el pago de separación.";

        Adicional[] seleccionados = new Adicional[20];
        int[] cantidadesSel = new int[20];
        int totalSel = 0;
        if (codigosAdicionales != null) {
            for (int i = 0; i < codigosAdicionales.length; i++) {
                if (codigosAdicionales[i] != null && !codigosAdicionales[i].trim().isEmpty()) {
                    if (totalSel == seleccionados.length) return "Se alcanzó el máximo de adicionales por venta.";
                    Adicional ad = buscarAdicional(codigosAdicionales[i].trim());
                    for (int j = 0; j < totalSel; j++) {
                        if (seleccionados[j].getCodigo().equalsIgnoreCase(codigosAdicionales[i].trim()))
                            return "No repita el código de un adicional en la venta.";
                    }
                    if (ad == null || !ad.getCodigoProyecto().equalsIgnoreCase(codigoProyecto))
                        return "El adicional " + codigosAdicionales[i] + " no pertenece al proyecto.";
                    int cantidad = cantidades[i];
                    if (cantidad <= 0 || ad.getCantidadDisponible() < cantidad)
                        return "No existe stock suficiente para " + ad.getNombre() + ".";
                    seleccionados[totalSel] = ad;
                    cantidadesSel[totalSel] = cantidad;
                    totalSel++;
                }
            }
        }

        PaquetePromocional paquete = null;
        if (codigoPaquete != null && !codigoPaquete.trim().isEmpty()) {
            paquete = buscarPaquete(codigoPaquete.trim());
            if (paquete == null || !paquete.getCodigoProyecto().equalsIgnoreCase(codigoProyecto))
                return "El paquete no pertenece al proyecto seleccionado.";
            if (!validarStockPaquete(paquete)) return "No hay stock suficiente para los adicionales del paquete.";
            for (int i = 0; i < totalSel; i++) {
                for (int j = 0; j < paquete.getTotalAdicionales(); j++) {
                    if (seleccionados[i].getCodigo().equalsIgnoreCase(paquete.getAdicionales()[j].getCodigo())) {
                        return "El adicional " + seleccionados[i].getNombre()
                                + " ya está incluido en el paquete. No lo agregue por separado.";
                    }
                }
            }
        }

        if (totalVentas == ventas.length) return "Se alcanzó el límite de ventas.";
        Venta venta = new Venta("CON-" + String.format("%05d", correlativoContrato),
                cliente, proyecto, unidad, montoSeparacion, cuotaInicial,
                numeroCuotas, new Date(), asesor);
        venta.setPaquete(paquete);
        for (int i = 0; i < totalSel; i++) venta.agregarAdicional(seleccionados[i], cantidadesSel[i]);
        double total = redondear(venta.calcularTotalVenta());
        if (!Double.isFinite(total) || total <= 0) return "El precio total debe ser un importe finito mayor que cero.";
        double minimo = cliente.getModalidadCompra().calcularCuotaInicialMinima(total);
        if (cuotaInicial < minimo) return "La cuota inicial mínima para " + cliente.getModalidadCompra().getNombre()
                + " es S/ " + String.format("%.2f", minimo) + ".";
        if (cuotaInicial > total) return "La cuota inicial no puede superar el precio total.";
        double cuotaMensual = (total - cuotaInicial) / numeroCuotas;
        if (cuotaMensual > cliente.getIngresoMensualFamiliar() * 0.30)
            return "La cuota mensual (S/ " + String.format("%.2f", cuotaMensual)
                    + ") supera el 30% del ingreso familiar.";

        if (dniCopropietario != null && !dniCopropietario.trim().isEmpty()) {
            String[] dnis = dniCopropietario.split(",");
            if (dnis.length > 5) return "Se permite registrar hasta cinco copropietarios.";
            for (int i = 0; i < dnis.length; i++) {
                String dni = dnis[i].trim();
                if (dni.isEmpty()) continue;
                Cliente copropietario = buscarCliente(dni);
                if (copropietario == null) return "No existe el DNI del copropietario: " + dni;
                if (copropietario.getDni().equals(cliente.getDni())) return "El cliente principal no puede ser su propio copropietario.";
                for (int j = 0; j < venta.getTotalCopropietarios(); j++) {
                    if (venta.getCopropietarios()[j].getDni().equals(dni)) return "No repita el DNI de un copropietario.";
                }
                venta.agregarCopropietario(copropietario);
            }
        }

        venta.fijarCondiciones();
        double saldoFinanciado = redondear(total - cuotaInicial);
        double montoCuota = Math.floor(saldoFinanciado / numeroCuotas * 100.0) / 100.0;
        // Se reparte el residual de centavos sin superar la capacidad de pago.
        int centavosExtra = (int) Math.round((saldoFinanciado - montoCuota * numeroCuotas) * 100.0);
        if (redondear(montoCuota + (centavosExtra > 0 ? 0.01 : 0)) > cliente.getIngresoMensualFamiliar() * 0.30 + 0.000001)
            return "La cuota mensual, ajustada a centavos, supera el 30% del ingreso familiar.";
        Calendar calendario = Calendar.getInstance();
        Date fechaBase = calendario.getTime();
        for (int i = 0; i < numeroCuotas; i++) {
            calendario.setTime(fechaBase);
            calendario.add(Calendar.MONTH, i + 1);
            double importe = redondear(montoCuota + (i < centavosExtra ? 0.01 : 0));
            venta.getCronograma()[i] = new Cuota(i + 1, calendario.getTime(), importe);
        }

        ventas[totalVentas++] = venta;
        correlativoContrato++;
        unidad.setEstado("Separada");
        for (int i = 0; i < totalSel; i++) seleccionados[i].setCantidadDisponible(
                seleccionados[i].getCantidadDisponible() - cantidadesSel[i]);
        descontarStockPaquete(paquete);
        crearComprobante(venta, tipoComprobante, "Pago de separación", montoSeparacion, 0, ruc, razonSocial);
        return "Venta registrada correctamente. Contrato: " + venta.getNumeroContrato()
                + "\nPrecio total: S/ " + String.format("%.2f", total)
                + "\nCuota mensual: S/ " + String.format("%.2f", cuotaMensual)
                + "\nLa unidad quedó en estado Separada.";
    }

    public boolean firmarContrato(String numeroContrato, String tipo, String ruc, String razonSocial) {
        actualizarEstados();
        Venta venta = buscarVenta(numeroContrato);
        if (venta == null || !venta.getEstado().equals("Separada") || totalComprobantes == comprobantes.length) return false;
        String error = validarComprobante(tipo, ruc, razonSocial);
        if (!error.isEmpty()) return false;
        double pendienteInicial = venta.getCuotaInicial() - venta.getMontoSeparacion();
        if (pendienteInicial > 0) {
            crearComprobante(venta, tipo, "Pago de cuota inicial", pendienteInicial, 0, ruc, razonSocial);
        }
        venta.setCuotaInicialPagada(true);
        venta.setFechaContrato(new Date());
        venta.setEstado("Contrato Firmado");
        venta.getUnidad().setEstado("Vendida");
        return true;
    }

    public String validarDatosFactura(String tipo, String ruc, String razonSocial) {
        return validarComprobante(tipo, ruc, razonSocial);
    }

    public boolean registrarPagoCuota(String numeroContrato, int numeroCuota,
                                      String tipo, String ruc, String razonSocial) {
        Venta venta = buscarVenta(numeroContrato);
        if (venta == null || totalComprobantes == comprobantes.length) return false;
        if (!venta.getEstado().equals("Contrato Firmado") && !venta.getEstado().equals("En Morosidad")) return false;
        String error = validarComprobante(tipo, ruc, razonSocial);
        if (!error.isEmpty()) return false;
        Cuota cuota = null;
        for (int i = 0; i < venta.getNumeroCuotas(); i++) {
            if (venta.getCronograma()[i] != null && venta.getCronograma()[i].getNumero() == numeroCuota) {
                cuota = venta.getCronograma()[i];
                break;
            }
        }
        if (cuota == null || cuota.isPagada()) return false;
        Date hoy = new Date();
        double interes = cuota.calcularInteresMoraPendiente(hoy, INTERES_MORA_MENSUAL);
        cuota.setInteresMora(interes);
        cuota.registrarPago(hoy);
        crearComprobante(venta, tipo, "Pago cuota " + numeroCuota,
                cuota.getMonto() + interes, interes, ruc, razonSocial);
        actualizarEstados();
        return true;
    }

    public boolean registrarDesembolsoBanco(String numeroContrato, double monto,
                                             String tipo, String ruc, String razonSocial) {
        actualizarEstados();
        Venta venta = buscarVenta(numeroContrato);
        if (!dineroValido(monto) || totalComprobantes == comprobantes.length) return false;
        if (venta == null || !venta.getModalidadContratada().requiereDesembolsoBanco()
                || (!venta.getEstado().equals("Contrato Firmado") && !venta.getEstado().equals("En Morosidad"))) return false;
        if (!validarComprobante(tipo, ruc, razonSocial).isEmpty()) return false;
        double saldo = venta.calcularSaldoPendiente();
        if (monto <= 0 || Math.abs(monto - saldo) > 0.001) return false;
        monto = redondear(monto);
        Date hoy = new Date();
        double interesPendiente = venta.calcularInteresesPendientes(hoy);
        venta.setDesembolsoBanco(venta.getDesembolsoBanco() + monto);
        for (int i = 0; i < venta.getNumeroCuotas(); i++) {
            Cuota cuota = venta.getCronograma()[i];
            if (cuota != null && !cuota.isPagada()) {
                cuota.setInteresMora(cuota.calcularInteresMoraPendiente(hoy, INTERES_MORA_MENSUAL));
                cuota.registrarPagoBanco(hoy);
            }
        }
        actualizarEstados();
        crearComprobante(venta, tipo, "Desembolso bancario del saldo pendiente", monto,
                interesPendiente, ruc, razonSocial);
        return true;
    }

    public void actualizarEstados() {
        Date hoy = new Date();
        for (int i = 0; i < totalVentas; i++) {
            Venta venta = ventas[i];
            if (venta.getEstado().equals("Separada")) {
                Calendar limite = Calendar.getInstance();
                limite.setTime(venta.getFechaSeparacion());
                limite.add(Calendar.DAY_OF_MONTH, 15);
                if (!hoy.before(limite.getTime())) {
                    venta.setEstado("Desistida");
                    venta.getUnidad().setEstado("Disponible");
                    for (int j = 0; j < venta.getTotalAdicionales(); j++) {
                        Adicional ad = venta.getAdicionales()[j];
                        ad.setCantidadDisponible(ad.getCantidadDisponible() + venta.getCantidadesAdicionales()[j]);
                    }
                    devolverStockPaquete(venta.getPaquete());
                }
            } else if (venta.getEstado().equals("Contrato Firmado")
                    || venta.getEstado().equals("En Morosidad")) {
                if (venta.contarCuotasVencidas(hoy) >= 3) {
                    venta.setEstado("En Morosidad");
                } else {
                    venta.setEstado("Contrato Firmado");
                }
            }
        }
    }

    public boolean registrarAvance(String codigoProyecto, String codigoTorre,
                                   String partida, double porcentaje, String usuarioIngeniero) {
        Empleado empleado = buscarEmpleadoUsuario(usuarioIngeniero);
        if (!(empleado instanceof IngenieroResidente)) return false;
        IngenieroResidente ingeniero = (IngenieroResidente) empleado;
        if (!ingeniero.getCodigoProyecto().equalsIgnoreCase(codigoProyecto)) return false;
        Proyecto proyecto = buscarProyecto(codigoProyecto);
        if (proyecto == null || !Double.isFinite(porcentaje) || porcentaje < 0 || porcentaje > 100 || totalAvances == avances.length) return false;
        Torre torre = proyecto.buscarTorre(codigoTorre);
        if (torre == null) return false;
        PartidaObra obj = torre.buscarPartida(partida);
        if (obj == null) return false;
        avances[totalAvances++] = new RegistroAvance(ingeniero.getDni(), codigoProyecto,
                codigoTorre, partida, obj.getPorcentaje(), porcentaje, obj.getPeso(), new Date());
        obj.setPorcentaje(porcentaje);
        return true;
    }

    public boolean entregarUnidad(String numeroContrato, String usuarioIngeniero) {
        actualizarEstados();
        Venta venta = buscarVenta(numeroContrato);
        Empleado empleado = buscarEmpleadoUsuario(usuarioIngeniero);
        if (venta == null || !(empleado instanceof IngenieroResidente)) return false;
        IngenieroResidente ingeniero = (IngenieroResidente) empleado;
        if (!ingeniero.getCodigoProyecto().equalsIgnoreCase(venta.getProyecto().getCodigo())) return false;
        if (!venta.getEstado().equals("Contrato Firmado") && !venta.getEstado().equals("En Morosidad")) return false;
        Torre torre = venta.getProyecto().buscarTorre(venta.getUnidad().getTorre());
        if (torre == null || !Double.isFinite(torre.calcularAvancePonderado()) || torre.calcularAvancePonderado() < 100
                || !Double.isFinite(venta.calcularSaldoPendiente()) || venta.calcularSaldoPendiente() > 0.001) return false;
        venta.setEstado("Entregada");
        venta.getUnidad().setEstado("Entregada");
        return true;
    }

    public ObservacionGarantia registrarObservacion(String numeroContrato, String descripcion, String usuarioIngeniero) {
        Venta venta = buscarVenta(numeroContrato);
        if (!textoValido(descripcion) || !ingenieroAutorizado(venta, usuarioIngeniero)
                || !venta.getEstado().equals("Entregada")
                || totalObservaciones == observaciones.length) return null;
        ObservacionGarantia obj = new ObservacionGarantia(
                "OBS-" + String.format("%04d", correlativoObservacion++),
                venta, descripcion, new Date());
        observaciones[totalObservaciones++] = obj;
        return obj;
    }

    public boolean cerrarObservacion(String codigo, String solucion, String usuarioIngeniero) {
        if (!textoValido(solucion)) return false;
        for (int i = 0; i < totalObservaciones; i++) {
            if (observaciones[i].getCodigo().equalsIgnoreCase(codigo)
                    && !observaciones[i].isCerrada()
                    && ingenieroAutorizado(observaciones[i].getVenta(), usuarioIngeniero)) {
                observaciones[i].cerrar(solucion);
                return true;
            }
        }
        return false;
    }

    private boolean ingenieroAutorizado(Venta venta, String usuarioIngeniero) {
        Empleado empleado = buscarEmpleadoUsuario(usuarioIngeniero);
        return venta != null && empleado instanceof IngenieroResidente
                && ((IngenieroResidente) empleado).getCodigoProyecto().equalsIgnoreCase(venta.getProyecto().getCodigo());
    }

    public RegistroAvance[] getAvances() { return avances; }
    public int getTotalAvances() { return totalAvances; }

    public Venta buscarVenta(String numeroContrato) {
        for (int i = 0; i < totalVentas; i++) {
            if (ventas[i].getNumeroContrato().equalsIgnoreCase(numeroContrato)) return ventas[i];
        }
        return null;
    }

    public UnidadInmobiliaria buscarUnidad(String codigoProyecto, String codigoUnidad) {
        Proyecto p = buscarProyecto(codigoProyecto);
        return p == null ? null : p.buscarUnidad(codigoUnidad);
    }

    public Empleado[] getEmpleados() { return empleados; }
    public int getTotalEmpleados() { return totalEmpleados; }
    public Proyecto[] getProyectos() { return proyectos; }
    public int getTotalProyectos() { return totalProyectos; }
    public Cliente[] getClientes() { return clientes; }
    public int getTotalClientes() { return totalClientes; }
    public ModalidadCompra[] getModalidadesCompra() { return modalidadesCompra; }
    public Adicional[] getAdicionales() { return adicionales; }
    public int getTotalAdicionales() { return totalAdicionales; }
    public PaquetePromocional[] getPaquetes() { return paquetes; }
    public int getTotalPaquetes() { return totalPaquetes; }
    public Venta[] getVentas() { return ventas; }
    public int getTotalVentas() { return totalVentas; }
    public Comprobante[] getComprobantes() { return comprobantes; }
    public int getTotalComprobantes() { return totalComprobantes; }
    public ObservacionGarantia[] getObservaciones() { return observaciones; }
    public int getTotalObservaciones() { return totalObservaciones; }
}
