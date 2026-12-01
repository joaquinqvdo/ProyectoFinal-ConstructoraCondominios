package clases;

public abstract class Empleado extends Usuario {
    protected String dni;
    protected String nombres;
    protected String apellidos;

    public Empleado(String dni, String nombres, String apellidos,
                    String usuario, String clave, String rol) {
        super(usuario, clave, rol);
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public abstract String getDescripcionCargo();
}
