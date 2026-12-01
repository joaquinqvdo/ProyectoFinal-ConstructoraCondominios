package clases;

public class Cliente {
    private String dni;
    private String nombres;
    private String apellidos;
    private String estadoCivil;
    private String dniConyuge;
    private String nombreConyuge;
    private String telefono;
    private String correo;
    private double ingresoMensualFamiliar;
    private ModalidadCompra modalidadCompra;

    public Cliente(String dni, String nombres, String apellidos, String telefono,
                   String correo, double ingresoMensualFamiliar,
                   ModalidadCompra modalidadCompra) {
        this(dni, nombres, apellidos, "Soltero", "", "", telefono, correo,
                ingresoMensualFamiliar, modalidadCompra);
    }

    public Cliente(String dni, String nombres, String apellidos, String estadoCivil,
                   String dniConyuge, String nombreConyuge, String telefono,
                   String correo, double ingresoMensualFamiliar,
                   ModalidadCompra modalidadCompra) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.estadoCivil = estadoCivil;
        this.dniConyuge = dniConyuge;
        this.nombreConyuge = nombreConyuge;
        this.telefono = telefono;
        this.correo = correo;
        this.ingresoMensualFamiliar = ingresoMensualFamiliar;
        this.modalidadCompra = modalidadCompra;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getNombreCompleto() { return nombres + " " + apellidos; }
    public String getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    public String getDniConyuge() { return dniConyuge; }
    public void setDniConyuge(String dniConyuge) { this.dniConyuge = dniConyuge; }
    public String getNombreConyuge() { return nombreConyuge; }
    public void setNombreConyuge(String nombreConyuge) { this.nombreConyuge = nombreConyuge; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public double getIngresoMensualFamiliar() { return ingresoMensualFamiliar; }
    public void setIngresoMensualFamiliar(double ingresoMensualFamiliar) { this.ingresoMensualFamiliar = ingresoMensualFamiliar; }
    public ModalidadCompra getModalidadCompra() { return modalidadCompra; }
    public void setModalidadCompra(ModalidadCompra modalidadCompra) { this.modalidadCompra = modalidadCompra; }
}
