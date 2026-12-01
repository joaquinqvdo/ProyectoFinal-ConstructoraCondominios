package clases;

public class AsesorInmobiliario extends Empleado {
    public AsesorInmobiliario(String dni, String nombres, String apellidos,
                              String usuario, String clave) {
        super(dni, nombres, apellidos, usuario, clave, "Asesor Inmobiliario");
    }

    @Override
    public String getDescripcionCargo() { return "Asesor Inmobiliario"; }
}
